package com.example.orderMeals.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;
@Data
public class Category {

    @TableId(type = IdType.AUTO)
    // 主键ID 自增
    private Integer id;
    // 分类名称 锅底 荤菜 素菜
    private String cateName;
    // 排序字段 控制前端展示顺序
    private Integer sort;
    // 创建时间
    private Date createTime;
}
