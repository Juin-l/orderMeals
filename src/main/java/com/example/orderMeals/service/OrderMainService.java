package com.example.orderMeals.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.orderMeals.entity.OrderMain;

import java.util.List;

public interface OrderMainService extends IService<OrderMain> {
    // 业务方法 根据openid 查询用户订单
    List<OrderMain> getOrderListByOpenid(String openid);
    // 业务方法 创建订单 封装主表表村逻辑
    boolean createOrder(OrderMain orderMain);
}
