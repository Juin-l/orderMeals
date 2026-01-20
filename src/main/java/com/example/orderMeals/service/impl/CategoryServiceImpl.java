package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.Category;
import com.example.orderMeals.mapper.CategoryMapper;
import com.example.orderMeals.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {}
