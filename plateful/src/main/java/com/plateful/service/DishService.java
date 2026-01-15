package com.plateful.service;

import com.plateful.entity.Dish;
import com.plateful.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 一人食菜品业务逻辑层
 */
@Service
public class DishService {

    @Autowired
    private DishRepository dishRepository;

    /**
     * 获取所有一人食菜品（核心推荐功能）
     */
    public List<Dish> getSingleMealDishes() {
        return dishRepository.findByIsSingleMeal(true);
    }

    /**
     * 按分类推荐一人食菜品（如早餐/午餐）
     */
    public List<Dish> getSingleMealDishesByCategory(String category) {
        return dishRepository.findByCategoryAndIsSingleMeal(category, true);
    }

    /**
     * 添加一人食菜品
     */
    public Dish addSingleMealDish(Dish dish) {
        dish.setIsSingleMeal(true);  // 强制标记为一人食
        return dishRepository.save(dish);
    }

    /**
     * 根据ID查询菜品详情
     */
    public Optional<Dish> getDishById(Long id) {
        return dishRepository.findById(id);
    }
}