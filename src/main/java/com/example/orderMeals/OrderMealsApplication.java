package com.example.orderMeals;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.orderMeals.mapper") // 扫描Mapper接口
public class OrderMealsApplication {

  public static void main(String[] args) {
    SpringApplication.run(OrderMealsApplication.class, args);
    System.out.println("=======火锅点餐后端启动========");
  }
}
