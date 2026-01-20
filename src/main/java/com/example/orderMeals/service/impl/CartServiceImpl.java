package com.example.orderMeals.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.orderMeals.entity.Cart;
import com.example.orderMeals.mapper.CartMapper;
import com.example.orderMeals.service.CartService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;
@Service
public class CartServiceImpl extends ServiceImpl<CartMapper,Cart> implements CartService {

    @Resource
    private CartMapper cartMapper;

    /**
     *
     * @param openid
     * @return
     */
    @Override
    public List<Map<String, Object>> getCartWithFood(String openid) {
        return cartMapper.getCartWithFood(openid);
    }

    /**
     *
     * @param cart
     * @return
     */
    @Override
    public boolean addOrUpdateCart(Cart cart) {
//        // 构造查询条件 同一个用户 + 同一个菜品
        LambdaQueryWrapper<Cart> queryWrapper = new LambdaQueryWrapper<Cart>();
        queryWrapper.eq(Cart::getOpenId,cart.getOpenId()).eq(Cart::getFoodId,cart.getFoodId());
        // 查询是否已存在
        Cart existCart = this.getOne(queryWrapper);
        if(existCart != null){
            // 存在则更新数量
            existCart.setNum(existCart.getNum() + cart.getNum());
            existCart.setUpdateTime(new Date());
            return this.updateById(existCart);
        }else{
            // 不存在则增加
            cart.setCreateTime(new Date());
            cart.setUpdateTime(new Date());
            return this.save(cart);
        }

    }

    /**
     *
     * @param openid
     * @return
     */
    @Override
    public boolean clearCart(String openid) {
        return cartMapper.clearCartByOpenid(openid);
    }
}
