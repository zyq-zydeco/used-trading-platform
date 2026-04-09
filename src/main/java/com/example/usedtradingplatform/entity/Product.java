package com.example.usedtradingplatform.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long categoryId;

    private String images;

    @Column(columnDefinition = "int default 0")
    private Integer viewCount = 0;

    @Column(columnDefinition = "int default 0")
    private Integer favoriteCount = 0;

    @Column(columnDefinition = "varchar(20) default '在售'")
    private String status = "在售";

    @Column(columnDefinition = "int default 0")
    private Integer stock = 1;

    private String condition; // 成色：全新、几乎全新、有使用痕迹等

    private String location;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}