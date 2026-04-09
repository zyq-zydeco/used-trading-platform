package com.example.usedtradingplatform.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String phone;

    private String avatar;

    private String address;

    @Column(columnDefinition = "int default 0")
    private Integer points = 0;

    @Column(columnDefinition = "int default 0")
    private Integer publishCount = 0;

    @Column(columnDefinition = "int default 0")
    private Integer soldCount = 0;

    @Column(columnDefinition = "varchar(20) default 'user'")
    private String role = "user";

    @Column(columnDefinition = "int default 1")
    private Integer status = 1;

    private LocalDateTime createTime;

    private LocalDateTime lastLoginTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}