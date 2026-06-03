package com.example.ss18b3.dto;
import lombok.Data;

@Data
public class OrderRequest {

    private Long productId;

    private Integer quantity;
}