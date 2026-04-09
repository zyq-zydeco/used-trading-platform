package com.example.usedtradingplatform.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductQueryDTO {
    private String keyword;
    private Long categoryId;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String condition;
    private Integer pageNum = 1;
    private Integer pageSize = 20;
}