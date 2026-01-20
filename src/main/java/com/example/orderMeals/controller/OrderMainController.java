package com.example.orderMeals.controller;

import com.example.orderMeals.entity.Cart;
import com.example.orderMeals.entity.Food;
import com.example.orderMeals.entity.OrderItem;
import com.example.orderMeals.entity.OrderMain;
import com.example.orderMeals.mapper.OrderMainMapper;
import com.example.orderMeals.service.CartService;
import com.example.orderMeals.service.FoodService;
import com.example.orderMeals.service.OrderItemService;
import com.example.orderMeals.service.OrderMainService;
import com.example.orderMeals.util.OrderNoUtil;
import com.example.orderMeals.util.Result;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** 订单主表控制器 处理订单创建 查询 状态修改请求 */
@RestController
@RequestMapping("/orderMain")
public class OrderMainController {

  @Resource private OrderMainService orderMainService;
  @Autowired private CartService cartService;
  @Autowired private FoodService foodService;
  @Autowired
  private OrderItemService orderItemService;

  /**
   * 获取用户的所有订单
   *
   * @param openid
   * @return
   */
  @GetMapping("/list/{openid}")
  public Result getOrderList(@PathVariable String openid) {
    List<OrderMain> orderList = orderMainService.getOrderListByOpenid(openid);
    return Result.ok().data("list", orderList);
  }

  /**
   * 创建订单
   * @param openid
   * @return
   */
  @PostMapping("/create/{openid}")
  public Result createOrder(@PathVariable String openid) {
    // 1. 查询购物车
    List<Cart> cartList = cartService.lambdaQuery().eq(Cart::getOpenId, openid).list();
    if (cartList.isEmpty()) {
      return Result.fail().msg("购物车为空无法下单");
    }
    // 2. 计算总价 + 封装订单详情
    BigDecimal totalPrice = new BigDecimal(0);
    List<OrderItem> orderItemList = new ArrayList<>();
    for (Cart cart : cartList) {
      Food food = foodService.getById(cart.getFoodId());
      BigDecimal itemPrice = food.getPrice().multiply(new BigDecimal(cart.getNum()));
      totalPrice = totalPrice.add(itemPrice);

      OrderItem orderItem = new OrderItem();
      orderItem.setFoodId(food.getId());
      orderItem.setFoodId(food.getId());
      orderItem.setPrice(food.getPrice());
      orderItem.setNum(cart.getNum());
      orderItemList.add(orderItem);
    }
    //3. 封装订单主表
    OrderMain orderMain = new OrderMain();
    orderMain.setOpenid(openid);
    orderMain.setTotalPrice(totalPrice);
    orderMain.setOrderNo(OrderNoUtil.getOrderNo());
    orderMain.setStatus(0);
    orderMain.setCreateTime(new Date());
    orderMainService.createOrder(orderMain);

    //4. 保存订单详情
    orderItemList.forEach(item -> item.setOrderId(orderMain.getId()));
    orderItemService.saveBatchItem(orderItemList);
    //5. 清空购物策划
    cartService.clearCart(openid);
    return Result.ok().msg("下单成功").data("orderNo", orderMain.getOrderNo());
  }

  /**
   * 修改订单状态
   * @param orderMain
   * @return 操作结果
   */
  @PostMapping("/updateStatus")
  public Result updateStatus(@RequestBody OrderMain orderMain) {
    boolean flag = orderMainService.updateById(orderMain);
    return flag ? Result.ok().msg("修改状态成功") : Result.fail().msg("状态修改失败");
  }
}
