package com.example.orderMeals.util;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class Result {
  private Integer code;
  private String message;
  private Map<String, Object> data = new HashMap<>();

  public static Result ok() {
    Result result = new Result();
    result.setCode(200);
    result.setMessage("success");
    return result;
  }

  public static Result fail() {
    Result result = new Result();
    result.setCode(500);
    result.setMessage("fail");
    return result;
  }


  public Result msg(String message) {
    this.setMessage(message);
    return this;
  }

  public Result data(String key, Object value) {
    this.data.put(key, value);
    return this;
  }
}
