package com.example.demo.dto;

import com.example.demo.entity.Enrollment;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class EnrollmentVO extends Enrollment {
    private String studentName;
    private String studentUsername;
    private String courseName;
    private String courseTime;
    private String courseLab;
    private String teacherName;
    private Integer courseHours;
}
