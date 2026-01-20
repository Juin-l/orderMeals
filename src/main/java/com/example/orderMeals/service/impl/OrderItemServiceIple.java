package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.OrderItem;
import com.example.orderMeals.mapper.OrderItemMapper;
import com.example.orderMeals.service.OrderItemService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrderItemServiceIple extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {

    @Resource
    private OrderItemMapper orderItemMapper;

    /**
     * 联表查询 获取订单 + 物品
     * @param orderId
     * @return
     */
    @Override
    public List<Map<String, Object>> getOrderItemWithFood(Long orderId) {
        return orderItemMapper.getOrderItemWithFood(orderId);
    }

    /**
     * 批量添加订单
     * @param list
     * @return
     */
    @Override
    public boolean saveBatchItem(List<OrderItem> list) {
        orderItemMapper.saveBatchOrderItem(list);
        return true;
    }
}
