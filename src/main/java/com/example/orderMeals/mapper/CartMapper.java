package com.example.orderMeals.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.orderMeals.entity.Cart;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface CartMapper extends BaseMapper<Cart> {
    // 自定义方法 联表查询购物车 + 菜品信息
    List<Map<String,Object>> getCartWithFood(String openid);
    // 自定义方法 根据openid清空购物车
    boolean clearCartByOpenid(String openid);

}
