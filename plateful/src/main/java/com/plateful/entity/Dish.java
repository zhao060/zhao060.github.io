package com.plateful.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 一人食菜品表
 */
@Data  // Lombok自动生成get/set/toString等方法
@Entity  // 标记为JPA实体
@Table(name = "dish")  // 对应数据库表名
public class Dish {
    @Id  // 主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 自增
    private Long id;

    @Column(name = "name", nullable = false, length = 100)  // 菜品名称
    private String name;

    @Column(name = "category", length = 50)  // 菜品分类（如早餐/午餐/晚餐）
    private String category;

    @Column(name = "calorie")  // 热量（大卡）
    private BigDecimal calorie;

    @Column(name = "is_single_meal", nullable = false)  // 是否为一人食（核心字段）
    private Boolean isSingleMeal = true;

    @Column(name = "description", columnDefinition = "TEXT")  // 菜品描述
    private String description;

    @Column(name = "steps", columnDefinition = "TEXT")  // 制作步骤
    private String steps;

    @Column(name = "create_time")
    private LocalDateTime createTime = LocalDateTime.now();
}