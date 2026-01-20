package com.example.orderMeals.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
@Data
public class Cart {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String openId;
    private Integer foodId;
    private Integer num;
    private Date createTime;
    private Date updateTime;
}
