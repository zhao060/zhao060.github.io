package com.plateful.repository;

import com.plateful.entity.FoodShare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodShareRepository extends JpaRepository<FoodShare, Long> {
    // 根据用户ID查询该用户的所有美食分享
    List<FoodShare> findByUserId(Long userId);
}