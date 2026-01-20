package com.example.orderMeals.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.orderMeals.entity.OrderMain;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

public interface OrderMainMapper extends BaseMapper<OrderMain> {
    // 自定义方法 根据openid 查询用户所有订单
    List<OrderMain> getOrderListByOpenid(String openid);
}
