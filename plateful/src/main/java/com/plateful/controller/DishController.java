package com.plateful.controller;

import com.plateful.entity.Dish;
import com.plateful.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 一人食菜品接口（前端调用）
 */
@RestController
@RequestMapping("/dish")  // 接口路径：/plateful/dish
public class DishController {

    @Autowired
    private DishService dishService;

    /**
     * 获取所有一人食菜品（推荐功能）
     * 请求示例：GET http://localhost:8080/plateful/dish/single-meal
     */
    @GetMapping("/single-meal")
    public ResponseEntity<List<Dish>> getSingleMealDishes() {
        List<Dish> dishes = dishService.getSingleMealDishes();
        return ResponseEntity.ok(dishes);
    }

    /**
     * 按分类获取一人食菜品
     * 请求示例：GET http://localhost:8080/plateful/dish/single-meal/category/午餐
     */
    @GetMapping("/single-meal/category/{category}")
    public ResponseEntity<List<Dish>> getSingleMealDishesByCategory(@PathVariable String category) {
        List<Dish> dishes = dishService.getSingleMealDishesByCategory(category);
        return ResponseEntity.ok(dishes);
    }

    /**
     * 添加一人食菜品
     * 请求示例：POST http://localhost:8080/plateful/dish
     * 请求体：{"name":"番茄炒蛋","category":"午餐","calorie":150.5,"description":"一人食超下饭","steps":"1. 打鸡蛋..."}
     */
    @PostMapping
    public ResponseEntity<Dish> addSingleMealDish(@RequestBody Dish dish) {
        Dish savedDish = dishService.addSingleMealDish(dish);
        return ResponseEntity.ok(savedDish);
    }

    /**
     * 获取菜品详情
     * 请求示例：GET http://localhost:8080/plateful/dish/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<Dish> getDishById(@PathVariable Long id) {
        return dishService.getDishById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}