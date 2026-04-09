package com.example.usedtradingplatform.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String orderNo;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Long buyerId;

    @Column(nullable = false)
    private Long sellerId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(columnDefinition = "varchar(20) default '待付款'")
    private String status = "待付款"; // 待付款、待发货、待收货、已完成、已取消、退款中

    private String receiverName;

    private String receiverPhone;

    private String receiverAddress;

    private String buyerRemark;

    private String sellerRemark;

    private LocalDateTime payTime;

    private LocalDateTime shipTime;

    private LocalDateTime confirmTime;

    private LocalDateTime createTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        orderNo = "TR" + System.currentTimeMillis() + (int)(Math.random() * 10000);
    }
}