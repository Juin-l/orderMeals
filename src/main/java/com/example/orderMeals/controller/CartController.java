package com.example.orderMeals.controller;

import com.example.orderMeals.entity.Cart;
import com.example.orderMeals.service.CartService;
import com.example.orderMeals.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
  @Resource private CartService cartService;

  /**
   * 查询用户购物车 请求路径 /cart/list/{openid}
   *
   * @param openid 用户openid
   * @return 购物车列表 含菜品信息
   */
  @GetMapping("/list/{openid}")
  public Result getCart(@PathVariable String openid) {
    return Result.ok().data("list", cartService.getCartWithFood(openid));
  }

  /**
   * 添加/更新购物车
   * 请求路径 /cart/add
   * @param cart 购物车项
   * @return 操作结果
   */
  @PostMapping("/add")
  public Result addCart(@RequestBody Cart cart) {
    boolean flag = cartService.addOrUpdateCart(cart);
    return flag ? Result.ok().msg("添加成功") : Result.fail().msg("添加失败");
  }
  @DeleteMapping("/clear/{openid}")
  public Result clearCart(@PathVariable String openid){
    boolean flag = cartService.clearCart(openid);
    return flag ? Result.ok().msg("清楚成功"):Result.fail().msg("清楚失败");
  }
}
