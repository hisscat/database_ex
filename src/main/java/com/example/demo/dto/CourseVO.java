package com.example.demo.dto;

import com.example.demo.entity.Course;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CourseVO extends Course {
    private String teacherName;
    private String labName;
}
