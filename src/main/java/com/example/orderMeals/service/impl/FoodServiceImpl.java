package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.Food;
import com.example.orderMeals.mapper.FoodMapper;
import com.example.orderMeals.service.FoodService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FoodServiceImpl extends ServiceImpl<FoodMapper, Food> implements FoodService {
    // 注入FoodMapper 调用自定义SQL方法
    @Resource
    private FoodMapper foodMapper;

    /**
     * 联表查询菜品 + 分类名称
     * @return 带分类的菜品列表
     */
    @Override
    public List<Food> getFoodWithCate() {
        return foodMapper.getFoodWithCate();
    }

    /**
     * 根据分类ID查询菜品
     * @param categoryId
     * @return 菜品分类
     */
    @Override
    public List<Food> getFoodByCategoryId(Integer categoryId) {
        return foodMapper.getFoodListByCateId(categoryId);
    }
}

