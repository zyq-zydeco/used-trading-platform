package com.example.usedtradingplatform.service;

import com.example.usedtradingplatform.entity.Product;
import com.example.usedtradingplatform.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    private final ProductMapper productMapper;

    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    // 发布商品
    public boolean publishProduct(Product product) {
        product.setCreateTime(LocalDateTime.now());
        product.setUpdateTime(LocalDateTime.now());
        product.setStatus("在售");
        product.setViewCount(0);
        product.setFavoriteCount(0);
        return productMapper.insert(product) > 0;
    }

    // 获取商品详情
    public Product getProductById(Long id) {
        productMapper.incrementViewCount(id);
        return productMapper.findById(id);
    }

    // 获取用户发布的商品
    public List<Product> getUserProducts(Long userId) {
        return productMapper.findByUserId(userId);
    }

    // 更新商品
    public boolean updateProduct(Product product) {
        product.setUpdateTime(LocalDateTime.now());
        return productMapper.update(product) > 0;
    }

    // 下架商品
    public boolean offShelf(Long id) {
        Product product = productMapper.findById(id);
        if (product != null) {
            product.setStatus("已下架");
            return productMapper.update(product) > 0;
        }
        return false;
    }

    // 搜索商品
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productMapper.findAllAvailable();
        }
        return productMapper.searchByKeyword(keyword);
    }

    // 按分类获取商品
    public List<Product> getProductsByCategory(Long categoryId) {
        return productMapper.findByCategory(categoryId);
    }

    // 获取最新商品
    public List<Product> getLatestProducts(int limit) {
        return productMapper.findLatest(limit);
    }

    // 获取所有在售商品
    public List<Product> getAllAvailableProducts() {
        return productMapper.findAllAvailable();
    }
}