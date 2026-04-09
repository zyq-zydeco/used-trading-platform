package com.example.usedtradingplatform.service;

import com.example.usedtradingplatform.entity.Order;
import com.example.usedtradingplatform.entity.Product;
import com.example.usedtradingplatform.mapper.OrderMapper;
import com.example.usedtradingplatform.mapper.ProductMapper;
import com.example.usedtradingplatform.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;
    private final UserMapper userMapper;

    public OrderService(OrderMapper orderMapper, ProductMapper productMapper, UserMapper userMapper) {
        this.orderMapper = orderMapper;
        this.productMapper = productMapper;
        this.userMapper = userMapper;
    }

    // 创建订单
    @Transactional
    public boolean createOrder(Order order) {
        Product product = productMapper.findById(order.getProductId());
        if (product == null || !"在售".equals(product.getStatus())) {
            return false;
        }
        order.setSellerId(product.getUserId());
        order.setTotalAmount(product.getPrice());
        return orderMapper.insert(order) > 0;
    }

    // 支付订单（模拟）
    @Transactional
    public boolean payOrder(Long orderId) {
        Order order = orderMapper.findById(orderId);
        if (order != null && "待付款".equals(order.getStatus())) {
            orderMapper.updateStatus(orderId, "待发货", LocalDateTime.now());
            return true;
        }
        return false;
    }

    // 发货
    @Transactional
    public boolean shipOrder(Long orderId) {
        Order order = orderMapper.findById(orderId);
        if (order != null && "待发货".equals(order.getStatus())) {
            orderMapper.ship(orderId, LocalDateTime.now());
            return true;
        }
        return false;
    }

    // 确认收货
    @Transactional
    public boolean confirmOrder(Long orderId) {
        Order order = orderMapper.findById(orderId);
        if (order != null && "待收货".equals(order.getStatus())) {
            orderMapper.confirm(orderId, LocalDateTime.now());
            // 更新商品状态
            Product product = productMapper.findById(order.getProductId());
            if (product != null) {
                product.setStatus("已售出");
                productMapper.update(product);
            }
            return true;
        }
        return false;
    }

    // 取消订单
    @Transactional
    public boolean cancelOrder(Long orderId) {
        Order order = orderMapper.findById(orderId);
        if (order != null && "待付款".equals(order.getStatus())) {
            orderMapper.cancel(orderId);
            return true;
        }
        return false;
    }

    // 获取买家订单
    public List<Order> getBuyerOrders(Long buyerId) {
        return orderMapper.findByBuyerId(buyerId);
    }

    // 获取卖家订单
    public List<Order> getSellerOrders(Long sellerId) {
        return orderMapper.findBySellerId(sellerId);
    }

    // 获取订单详情
    public Order getOrderById(Long id) {
        return orderMapper.findById(id);
    }
}