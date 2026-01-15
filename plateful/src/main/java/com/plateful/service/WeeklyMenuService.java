package com.plateful.service;

import com.plateful.entity.WeeklyMenu;
import com.plateful.repository.WeeklyMenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WeeklyMenuService {

    @Autowired
    private WeeklyMenuRepository weeklyMenuRepository;

    /**
     * 为用户添加每周定制菜谱
     */
    public WeeklyMenu addWeeklyMenu(WeeklyMenu weeklyMenu) {
        return weeklyMenuRepository.save(weeklyMenu);
    }

    /**
     * 根据用户ID查询每周菜谱
     */
    public List<WeeklyMenu> getWeeklyMenuByUserId(Long userId) {
        return weeklyMenuRepository.findByUserId(userId);
    }

    /**
     * 根据ID查询菜谱详情
     */
    public Optional<WeeklyMenu> getWeeklyMenuById(Long id) {
        return weeklyMenuRepository.findById(id);
    }
}