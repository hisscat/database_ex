package com.example.demo.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Lab {
    private Long id;
    private String name;
    private Integer capacity;
    private LocalDateTime createdAt;
}
