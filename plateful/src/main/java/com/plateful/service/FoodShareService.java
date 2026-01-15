package com.plateful.service;

import com.plateful.entity.FoodShare;
import com.plateful.repository.FoodShareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodShareService {

    @Autowired
    private FoodShareRepository foodShareRepository;

    /**
     * 发布美食分享
     */
    public FoodShare publishFoodShare(FoodShare foodShare) {
        return foodShareRepository.save(foodShare);
    }

    /**
     * 根据用户ID查询分享
     */
    public List<FoodShare> getFoodShareByUserId(Long userId) {
        return foodShareRepository.findByUserId(userId);
    }

    /**
     * 查询所有美食分享（首页展示）
     */
    public List<FoodShare> getAllFoodShares() {
        return foodShareRepository.findAll();
    }

    /**
     * 根据ID查询分享详情
     */
    public Optional<FoodShare> getFoodShareById(Long id) {
        return foodShareRepository.findById(id);
    }
}