package com.kiwa.booksys2.service.Impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kiwa.booksys2.domain.User;
import com.kiwa.booksys2.service.IUserService;

@Service
public class UserServiceImpl extends ServiceImpl<BaseMapper<User>, User> implements IUserService {

}
