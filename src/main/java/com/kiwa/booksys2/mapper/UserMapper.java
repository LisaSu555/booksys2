package com.kiwa.booksys2.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kiwa.booksys2.domain.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
