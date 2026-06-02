package com.example.demo.service;

import com.example.demo.dto.CourseVO;
import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public List<CourseVO> findAll() {
        return courseRepository.findAllWithJoin();
    }

    public CourseVO findById(Long id) {
        return courseRepository.findByIdWithJoin(id);
    }

    public List<CourseVO> findByTeacherId(Long teacherId) {
        return courseRepository.findByTeacherIdWithJoin(teacherId);
    }

    public Course create(Course course) {
        courseRepository.insert(course);
        return course;
    }

    public Course update(Long id, Course data) {
        data.setId(id);
        courseRepository.update(data);
        return data;
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}
