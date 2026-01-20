package com.example.orderMeals.controller;

import com.example.orderMeals.entity.Food;
import com.example.orderMeals.entity.OrderItem;
import com.example.orderMeals.service.OrderItemService;
import com.example.orderMeals.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orderItem")
public class OrderItemController {
     @Resource
    private OrderItemService orderItemService;

    /**
     * 根据订单获取详细信息
     * @param orderId
     * @return
     */
    @GetMapping("/list/{orderId}")
     public Result getByOrderId(@PathVariable Long orderId){
        return Result.ok().data("list",orderItemService.getOrderItemWithFood(orderId));
     }
}
