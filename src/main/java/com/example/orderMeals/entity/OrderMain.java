package com.example.orderMeals.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class OrderMain {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private String openid;
    private BigDecimal totalPrice;
    private Integer status; // 0-待支付 1-已支付 2-已完成 3-已取消
    private Date payTime;
    private Date createTime;
}
