package com.plateful.repository;

import com.plateful.entity.WeeklyMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeeklyMenuRepository extends JpaRepository<WeeklyMenu, Long> {
    // 根据用户ID查询该用户的所有每周菜谱
    List<WeeklyMenu> findByUserId(Long userId);
}