package com.example.orderMeals.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.orderMeals.entity.Category;
import org.apache.ibatis.annotations.Mapper;

@Mapper
// 继承了BaseMapper 自定获取增删改查 分页等基础操作
public interface CategoryMapper extends BaseMapper<Category> {
    // Mybatis-Plus 自动实现所有基础操作
}
