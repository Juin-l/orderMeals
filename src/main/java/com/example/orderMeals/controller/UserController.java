package com.example.orderMeals.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.orderMeals.entity.User;
import com.example.orderMeals.mapper.UserMapper;
import com.example.orderMeals.service.UserService;
import com.example.orderMeals.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * 用户处理器
 * 处理用户登陆相关请求
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    /**
     * 微信用户登陆/注册
     * 前端场景 小程序权限登陆
     * 请求方式 POST
     * 请求路径 /user/login
     * @param user 前端传入的用户信息包含openid
     * @return 用户信息
     */
    public Result login(@RequestBody User user){
        // 查询用户是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<User>();
        queryWrapper.eq(User::getOpenId,user.getOpenId());
        User existUser = userService.getOne(queryWrapper);
        if(existUser != null){
            // 存在则返回已有用户信息
            return Result.ok().data("user",existUser);

        }else{
            // 不存在则新增用户
            user.setCreateTime(new Date());
            userService.save(user);
            return Result.ok().data("user",user);
        }
    }
}
