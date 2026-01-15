package com.plateful.controller;

import com.plateful.entity.WeeklyMenu;
import com.plateful.service.WeeklyMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weekly-menu")
public class WeeklyMenuController {

    @Autowired
    private WeeklyMenuService weeklyMenuService;

    /**
     * 添加每周定制菜谱
     * 请求示例：POST http://localhost:8081/plateful/weekly-menu
     * 请求体：{"userId":1,"weekStart":"2026-01-15","weekEnd":"2026-01-21","menuContent":"{\"周一\":\"番茄炒蛋\",\"周二\":\"青椒肉丝\"}"}
     */
    @PostMapping
    public ResponseEntity<WeeklyMenu> addWeeklyMenu(@RequestBody WeeklyMenu weeklyMenu) {
        WeeklyMenu savedMenu = weeklyMenuService.addWeeklyMenu(weeklyMenu);
        return ResponseEntity.ok(savedMenu);
    }

    /**
     * 根据用户ID查询每周菜谱
     * 请求示例：GET http://localhost:8081/plateful/weekly-menu/user/1
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WeeklyMenu>> getWeeklyMenuByUserId(@PathVariable Long userId) {
        List<WeeklyMenu> menus = weeklyMenuService.getWeeklyMenuByUserId(userId);
        return ResponseEntity.ok(menus);
    }

    /**
     * 根据ID查询菜谱详情
     * 请求示例：GET http://localhost:8081/plateful/weekly-menu/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<WeeklyMenu> getWeeklyMenuById(@PathVariable Long id) {
        return weeklyMenuService.getWeeklyMenuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}