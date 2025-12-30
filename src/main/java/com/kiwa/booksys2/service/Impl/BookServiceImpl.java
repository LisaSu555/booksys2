package com.kiwa.booksys2.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kiwa.booksys2.base.Enum.DeleteStatusEnum;
import com.kiwa.booksys2.domain.Book;
import com.kiwa.booksys2.mapper.BookMapper;
import com.kiwa.booksys2.service.IBookService;

@Service
public class BookServiceImpl extends ServiceImpl<BaseMapper<Book>, Book> implements IBookService {

	@Autowired
	private BookMapper bookMapper;

	@Override
	@Transactional(rollbackFor = Exception.class) // 建议加上事务，保证数据一致性
	public boolean save(Book book) {
		// 使用 lambda 语法更安全（防止字段名写错）
		Long count = this.lambdaQuery().eq(Book::getName, book.getName()).count();

		if (count > 0) {
			// 你也可以在这里直接 throw 一个自定义异常，比如 throw new BusinessException("名称重复");
			return false;
		}

		bookMapper.save(book);
		return true;
	}

	@Override
	public boolean softDelete(int id) {
		// 1. 先查出这条记录（确保数据存在）
		Book book = this.getById(id);
		if (book == null) {
			return false;
		}

		// 2. 设置状态为已删除
		// 这里的 DeleteStatusEnum.DELETED 会被 MP 自动转为数据库里的 1
		book.setDelete(DeleteStatusEnum.DELETED);

		// 3. 调用 MP 自带的 updateById 方法
		// 它会生成 SQL: UPDATE book SET `delete` = 1 WHERE id = ?
		return this.updateById(book);
	}

	@Override
	public boolean updateBook(Book book) {
		// 1. 如果你想在修改前再做一次重名检查（排除掉当前这本书本身）
		if (book.getName() != null) {
			// 排除自己：WHERE name ='xxx'AND id !=currentId；名称相同但id不同
			Long count = this.lambdaQuery().eq(Book::getName, book.getName()).ne(Book::getId, book.getId()).count();
			// 能查得到结果就说明名称已经被使用了，那就不能保存了，需要重新修改名称了
			if (count > 0) {
				return false;
			}
		}

		// 2. 调用 MP 自带的根据 ID 修改方法
		// 它会智能生成 SQL，只更新你传入的对象里有值的字段
		return this.updateById(book);
	}

}
