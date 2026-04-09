package com.example.usedtradingplatform.service;

import com.example.usedtradingplatform.entity.Product;
import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.mapper.ProductMapper;
import com.example.usedtradingplatform.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserMapper userMapper;
    private final ProductMapper productMapper;

    public AdminService(UserMapper userMapper, ProductMapper productMapper) {
        this.userMapper = userMapper;
        this.productMapper = productMapper;
    }

    // 获取所有用户
    public List<User> getAllUsers() {
        return userMapper.findAllUsers();
    }

    // 禁用用户
    public boolean disableUser(Long userId) {
        User user = userMapper.findById(userId);
        if (user != null && !"admin".equals(user.getRole())) {
            user.setStatus(0);
            return userMapper.update(user) > 0;
        }
        return false;
    }

    // 启用用户
    public boolean enableUser(Long userId) {
        User user = userMapper.findById(userId);
        if (user != null) {
            user.setStatus(1);
            return userMapper.update(user) > 0;
        }
        return false;
    }

    // 获取所有商品
    public List<Product> getAllProducts() {
        return productMapper.findAllAvailable();
    }

    // 强制下架商品
    public boolean forceOffShelf(Long productId) {
        Product product = productMapper.findById(productId);
        if (product != null) {
            product.setStatus("已下架");
            return productMapper.update(product) > 0;
        }
        return false;
    }

    // 删除商品
    public boolean deleteProduct(Long productId) {
        // 这里做软删除，实际可以修改状态
        return forceOffShelf(productId);
    }

    // 获取统计数据
    public StatData getStatistics() {
        StatData data = new StatData();
        data.userCount = userMapper.countUsers();
        data.productCount = productMapper.findAllAvailable().size();
        return data;
    }

    public static class StatData {
        public int userCount;
        public int productCount;
    }
}