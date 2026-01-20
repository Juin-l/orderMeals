package com.example.orderMeals.controller;

import com.example.orderMeals.mapper.FoodMapper;
import com.example.orderMeals.service.FoodService;
import com.example.orderMeals.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/food")
public class FoodController {
  @Resource private FoodService foodService;

  /**
   *
   * @param cateId
   * @return 菜品列表
   */
  @GetMapping("list/{cateId}")
  public Result getByCateId(@PathVariable Integer cateId) {
    return Result.ok().data("list", foodService.getFoodByCategoryId(cateId));
  }

  /**
   *
   * @return 带分类的菜品列表
   */
  @GetMapping("/all")
  public Result getAll(){
    return Result.ok().data("list",foodService.getFoodWithCate());
  }
}
