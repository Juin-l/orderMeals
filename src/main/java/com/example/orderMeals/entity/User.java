package com.example.orderMeals.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.Data;

import java.util.Date;
@Data
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String openId;
    private String nickName;
    private String avatarUrl;
    private String phone;
    private Date createTime;
}
