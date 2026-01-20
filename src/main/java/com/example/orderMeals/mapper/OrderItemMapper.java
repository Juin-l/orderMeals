package com.example.orderMeals.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.orderMeals.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {
    //自定义方法 根据订单ID查询详情 + 菜品图片
    List<Map<String,Object>> getOrderItemWithFood(Long orderId);
    // 自定义方法 批量插入订单详情
    void saveBatchOrderItem(List<OrderItem> list);
}
