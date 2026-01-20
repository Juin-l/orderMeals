package com.example.orderMeals.controller;

import com.example.orderMeals.service.CategoryService;
import com.example.orderMeals.util.Result;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/category")
public class CategoryController {
  @Autowired
  private CategoryService categoryService;

  @GetMapping("/all")
  public Result getAll() {
    return Result.ok().data("list", categoryService.list());
  }
}
