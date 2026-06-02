package com.example.demo.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Course {
    private Long id;
    private String name;
    private Integer hours;
    private Long teacherId;
    private Long labId;
    private String time;
    private Integer capacity;
    private LocalDateTime createdAt;
}
