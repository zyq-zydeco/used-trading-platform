package com.example.usedtradingplatform.config;

import com.example.usedtradingplatform.entity.Category;
import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.mapper.CategoryMapper;
import com.example.usedtradingplatform.mapper.UserMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserMapper userMapper, CategoryMapper categoryMapper) {
        return args -> {
            // 初始化用户
            userMapper.deleteAllUsers();
            User newUser = new User();
            newUser.setUsername("testuser");
            newUser.setPassword("test123");
            newUser.setPhone("13800000000");
            newUser.setRole("user");
            newUser.setStatus(1);
            userMapper.insert(newUser);
            System.out.println("测试账号: testuser / test123");

            // 初始化分类
            List<Category> existingCategories = categoryMapper.findAll();
            if (existingCategories.isEmpty()) {
                List<Category> categories = Arrays.asList(
                    createCategory("手机数码", 1),
                    createCategory("电脑办公", 2),
                    createCategory("家用电器", 3),
                    createCategory("家居生活", 4),
                    createCategory("服装鞋包", 5),
                    createCategory("美妆个护", 6),
                    createCategory("运动户外", 7),
                    createCategory("图书音像", 8)
                );
                for (Category cat : categories) {
                    categoryMapper.insert(cat);
                }
                System.out.println("初始化分类完成: " + categories.size() + "个");
            }
        };
    }

    private Category createCategory(String name, int sort) {
        Category category = new Category();
        category.setName(name);
        category.setSort(sort);
        category.setStatus(1);
        return category;
    }
}