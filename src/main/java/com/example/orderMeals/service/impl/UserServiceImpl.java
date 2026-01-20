package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.User;
import com.example.orderMeals.mapper.UserMapper;
import com.example.orderMeals.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {}
