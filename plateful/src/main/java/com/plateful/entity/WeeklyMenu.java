package com.plateful.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 每周定制菜谱表
 */
@Data
@Entity
@Table(name = "weekly_menu")
public class WeeklyMenu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)  // 关联用户ID
    private Long userId;

    @Column(name = "week_start", nullable = false)  // 每周开始日期
    private LocalDate weekStart;

    @Column(name = "week_end", nullable = false)  // 每周结束日期
    private LocalDate weekEnd;

    @Column(name = "menu_content", columnDefinition = "TEXT")  // 菜谱内容（JSON格式存储每日菜品）
    private String menuContent;

    @Column(name = "create_time")
    private LocalDateTime createTime = LocalDateTime.now();
}