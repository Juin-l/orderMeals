package com.example.orderMeals.util;

import cn.hutool.core.date.DateUtil;

import java.util.Random;

public class OrderNoUtil {
    public static String getOrderNo() {
        String date = DateUtil.format(DateUtil.date(),"yyyyMMddHHmmss");
        String random = String.valueOf(new Random().nextInt(9000) + 1000);
        return date + random;
    }
}
