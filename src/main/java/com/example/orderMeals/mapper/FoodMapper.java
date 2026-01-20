package com.example.orderMeals.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.orderMeals.entity.Food;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface FoodMapper extends BaseMapper<Food> {
    List<Food> getFoodWithCate();

    List<Food> getFoodListByCateId(Integer categoryId);
}
