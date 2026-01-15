package com.plateful.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 美食分享表
 */
@Data
@Entity
@Table(name = "food_share")
public class FoodShare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title", nullable = false, length = 200)  // 分享标题
    private String title;

    @Column(name = "content", columnDefinition = "TEXT")  // 分享内容
    private String content;

    @Column(name = "cover_url")  // 封面图片URL
    private String coverUrl;

    @Column(name = "create_time")
    private LocalDateTime createTime = LocalDateTime.now();
}