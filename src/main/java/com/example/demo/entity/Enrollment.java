package com.example.demo.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Enrollment {
    private Long id;
    private Long studentId;
    private Long courseId;
    private String attendance;
    private Integer grade;
    private LocalDateTime createdAt;
}
