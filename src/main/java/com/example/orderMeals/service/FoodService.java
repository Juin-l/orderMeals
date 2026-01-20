package com.example.orderMeals.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.orderMeals.entity.Food;
import org.springframework.stereotype.Service;

import java.util.List;

/*
* 菜品服务接口
* */

public interface FoodService extends IService<Food> {
    List<Food> getFoodWithCate();
    List<Food> getFoodByCategoryId(Integer categoryId);
}
