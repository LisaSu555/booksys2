package com.kiwa.booksys2.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kiwa.booksys2.base.ResultMsg;
import com.kiwa.booksys2.base.Enum.DeleteStatusEnum;
import com.kiwa.booksys2.base.Enum.ExecuteResult;
import com.kiwa.booksys2.domain.Book;
import com.kiwa.booksys2.service.IBookService;

@CrossOrigin
@RestController
@RequestMapping("/book")
public class BookController {

	@Autowired
	private IBookService bookService;

	@GetMapping("/getbyid")
	public ResultMsg<Book> getBookById(int id) {
		Book book = new Book();
		book.setId(id);
		book.setName("倚天屠龙记");
		book.setPrice(BigDecimal.valueOf(100));
		book.setDelete(DeleteStatusEnum.NOT_DELETED);

		ResultMsg<Book> result = ResultMsg.success(ExecuteResult.SUCCESS.getMessage(), book);

		return result;
	}

	@GetMapping("/list")
	public ResultMsg<IPage<Book>> getBookPage(@RequestParam(required = false) String name,
			@RequestParam(defaultValue = "1") Integer currentPage, @RequestParam(defaultValue = "5") Integer pageSize) {

		// 1. 创建分页对象 (当前页, 每页条数)
		Page<Book> pageConfig = new Page<>(currentPage, pageSize);

		// 2. 构建查询条件
		LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
		// 如果 name 不为空，则添加模糊查询条件：WHERE name LIKE '%name%'
		wrapper.like(StringUtils.hasText(name), Book::getName, name);
		// 排序：按 ID 降序排列，新添加的书排在前面
		wrapper.orderByAsc(Book::getId);

		// 3. 执行分页查询
		// 注意：bookService.page 方法会自动统计总条数并查询当前页数据
		IPage<Book> pageData = bookService.page(pageConfig, wrapper);

		// 4. 返回统一结果对象
		return ResultMsg.success("查询成功", pageData);
	}

	@PostMapping("/save")
	public ResultMsg<Book> saveBook(@RequestBody Book book) {
		Boolean result = bookService.save(book);
		String msg = result == true ? ExecuteResult.SUCCESS.getMessage()
				: book.getName() + ExecuteResult.DUPLICATENAME.getMessage();
		return ResultMsg.success(msg, book);
	}

	@PostMapping("/delete/{id}")
	public ResultMsg<Book> delete(@PathVariable int id) {
		boolean success = bookService.softDelete(id);
		if (success) {
			return ResultMsg.success(ExecuteResult.SUCCESS.getMessage(), null);
		}
		return ResultMsg.error(ExecuteResult.DATAISNULL.getCode(), ExecuteResult.DATAISNULL.getMessage());
	}

	@PutMapping("/update")
	public ResultMsg<Book> update(@RequestBody Book book) {
		// 校验传过来的对象的id：修改时 ID 必须存在
		if (book.getId() <= 0) {
			return ResultMsg.error(ExecuteResult.LOSTID.getCode(), ExecuteResult.LOSTID.getMessage());
		}

		boolean success = bookService.updateBook(book);
		if (success) {
			return ResultMsg.success(ExecuteResult.SUCCESS.getMessage(), null);
		}
		return ResultMsg.error(ExecuteResult.DUPLICATENAME.getCode(), ExecuteResult.DUPLICATENAME.getMessage());
	}

}
