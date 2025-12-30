package com.kiwa.booksys2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kiwa.booksys2.domain.Book;

public interface IBookService extends IService<Book> {

	@Override
	boolean save(Book book);

	boolean softDelete(int id);

	boolean updateBook(Book book);

}
