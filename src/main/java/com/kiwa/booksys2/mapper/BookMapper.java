package com.kiwa.booksys2.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kiwa.booksys2.domain.Book;

public interface BookMapper extends BaseMapper<Book> {
	void save(Book book);
}
