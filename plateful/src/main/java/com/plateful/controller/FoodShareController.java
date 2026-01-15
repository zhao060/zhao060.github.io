package com.plateful.controller;

import com.plateful.entity.FoodShare;
import com.plateful.service.FoodShareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food-share")
public class FoodShareController {

    @Autowired
    private FoodShareService foodShareService;

    /**
     * 发布美食分享
     * 请求示例：POST http://localhost:8081/plateful/food-share
     * 请求体：{"userId":1,"title":"一人食番茄炒蛋超香","content":"做法超简单，新手也能会！","coverUrl":"https://xxx.jpg"}
     */
    @PostMapping
    public ResponseEntity<FoodShare> publishFoodShare(@RequestBody FoodShare foodShare) {
        FoodShare savedShare = foodShareService.publishFoodShare(foodShare);
        return ResponseEntity.ok(savedShare);
    }

    /**
     * 查询所有美食分享（首页展示）
     * 请求示例：GET http://localhost:8081/plateful/food-share
     */
    @GetMapping
    public ResponseEntity<List<FoodShare>> getAllFoodShares() {
        List<FoodShare> shares = foodShareService.getAllFoodShares();
        return ResponseEntity.ok(shares);
    }

    /**
     * 根据用户ID查询分享
     * 请求示例：GET http://localhost:8081/plateful/food-share/user/1
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FoodShare>> getFoodShareByUserId(@PathVariable Long userId) {
        List<FoodShare> shares = foodShareService.getFoodShareByUserId(userId);
        return ResponseEntity.ok(shares);
    }

    /**
     * 根据ID查询分享详情
     * 请求示例：GET http://localhost:8081/plateful/food-share/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<FoodShare> getFoodShareById(@PathVariable Long id) {
        return foodShareService.getFoodShareById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}