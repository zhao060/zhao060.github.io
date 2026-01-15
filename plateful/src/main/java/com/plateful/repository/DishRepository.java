package com.plateful.repository;

import com.plateful.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 一人食菜品数据库访问层（JPA自动实现CRUD）
 */
@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {
    // 自定义查询：查询所有一人食菜品
    List<Dish> findByIsSingleMeal(Boolean isSingleMeal);

    // 自定义查询：按分类查询一人食菜品
    List<Dish> findByCategoryAndIsSingleMeal(String category, Boolean isSingleMeal);
}