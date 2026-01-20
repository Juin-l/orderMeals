package com.example.orderMeals.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.orderMeals.entity.OrderItem;

import java.util.List;
import java.util.Map;

public interface OrderItemService extends IService<OrderItem> {
    // 业务方法 根据订单ID 查询详情 + 菜品图片
    List<Map<String,Object>> getOrderItemWithFood(Long orderId);
    // 业务方法 批量保存订单详情
    boolean saveBatchItem(List<OrderItem> list);
}
