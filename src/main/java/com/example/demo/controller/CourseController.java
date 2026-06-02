package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.CourseVO;
import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ApiResponse<List<CourseVO>> list() {
        return ApiResponse.ok(courseService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseVO> getById(@PathVariable Long id) {
        return ApiResponse.ok(courseService.findById(id));
    }

    @GetMapping("/teacher/{teacherId}")
    public ApiResponse<List<CourseVO>> listByTeacher(@PathVariable Long teacherId) {
        return ApiResponse.ok(courseService.findByTeacherId(teacherId));
    }

    @PostMapping
    public ApiResponse<Course> create(@RequestBody Course course) {
        courseService.create(course);
        return ApiResponse.ok(course);
    }

    @PutMapping("/{id}")
    public ApiResponse<Course> update(@PathVariable Long id, @RequestBody Course course) {
        courseService.update(id, course);
        return ApiResponse.ok(course);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ApiResponse.ok();
    }
}
