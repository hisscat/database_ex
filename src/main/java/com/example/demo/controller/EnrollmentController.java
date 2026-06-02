package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.Enrollment;
import com.example.demo.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @GetMapping
    public ApiResponse<?> list(@RequestParam(required = false) String type,
                                @RequestParam(required = false) Long id) {
        if ("student".equals(type) && id != null) {
            return ApiResponse.ok(enrollmentService.findByStudentId(id));
        }
        if ("course".equals(type) && id != null) {
            return ApiResponse.ok(enrollmentService.findByCourseId(id));
        }
        return ApiResponse.ok(enrollmentService.findAll());
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<?> listByStudent(@PathVariable Long studentId) {
        return ApiResponse.ok(enrollmentService.findByStudentId(studentId));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<?> listByCourse(@PathVariable Long courseId) {
        return ApiResponse.ok(enrollmentService.findByCourseId(courseId));
    }

    @PostMapping
    public ApiResponse<?> enroll(@RequestBody Map<String, Long> body) {
        try {
            Enrollment e = enrollmentService.enroll(body.get("studentId"), body.get("courseId"));
            return ApiResponse.ok(e);
        } catch (RuntimeException e) {
            return ApiResponse.fail(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> drop(@PathVariable Long id) {
        enrollmentService.drop(id);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/attendance")
    public ApiResponse<?> updateAttendance(@PathVariable Long id, @RequestBody Map<String, String> body) {
        enrollmentService.updateAttendance(id, body.get("attendance"));
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/grade")
    public ApiResponse<?> updateGrade(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        try {
            enrollmentService.updateGrade(id, body.get("grade"));
            return ApiResponse.ok();
        } catch (RuntimeException e) {
            return ApiResponse.fail(e.getMessage());
        }
    }
}
