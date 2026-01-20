package com.example.orderMeals.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class Food {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String foodName;
    private Integer createId;
    private Date createTime;
    private BigDecimal price;
    private Integer stoke;
    private String imgUrl;
    private String desc;

}

