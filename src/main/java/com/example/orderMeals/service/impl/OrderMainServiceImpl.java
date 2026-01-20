package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.OrderMain;
import com.example.orderMeals.mapper.OrderMainMapper;
import com.example.orderMeals.service.OrderMainService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderMainServiceImpl extends ServiceImpl<OrderMainMapper, OrderMain> implements OrderMainService {

    @Resource
    private OrderMainMapper orderMainMapper;

    /**
     * 根据openid 查询用户订单
     * @param openid 用户openid
     * @return 订单列表
     */
    @Override
    public List<OrderMain> getOrderListByOpenid(String openid) {
        return orderMainMapper.getOrderListByOpenid(openid);
    }

    /**
     * 创建订单
     * @param orderMain 订单对象
     * @return 保存结果
     */
    @Override
    public boolean createOrder(OrderMain orderMain) {
        return this.save(orderMain);
    }
}
