package com.example.orderMeals.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.orderMeals.entity.Cart;

import java.util.List;
import java.util.Map;

public interface CartService extends IService<Cart> {

    List<Map<String, Object>> getCartWithFood(String openid);

    boolean addOrUpdateCart(Cart cart);

    boolean clearCart(String openid);
}
