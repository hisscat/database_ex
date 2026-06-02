package com.example.demo.service;

import com.example.demo.dto.CourseVO;
import com.example.demo.dto.EnrollmentVO;
import com.example.demo.entity.Enrollment;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    public List<EnrollmentVO> findAll() {
        return enrollmentRepository.findAllWithJoin();
    }

    public List<EnrollmentVO> findByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentIdWithJoin(studentId);
    }

    public List<EnrollmentVO> findByCourseId(Long courseId) {
        return enrollmentRepository.findByCourseIdWithJoin(courseId);
    }

    public Enrollment enroll(Long studentId, Long courseId) {
        if (enrollmentRepository.countByStudentAndCourse(studentId, courseId) > 0) {
            throw new RuntimeException("已选过该课程");
        }
        CourseVO course = courseRepository.findByIdWithJoin(courseId);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        int count = enrollmentRepository.countByCourseId(courseId);
        if (count >= course.getCapacity()) {
            throw new RuntimeException("课程已满");
        }
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollment.setAttendance("正常");
        enrollmentRepository.insert(enrollment);
        return enrollment;
    }

    public void drop(Long enrollmentId) {
        enrollmentRepository.deleteById(enrollmentId);
    }

    public void updateAttendance(Long id, String attendance) {
        enrollmentRepository.updateAttendance(id, attendance);
    }

    public void updateGrade(Long id, Integer grade) {
        if (grade < 0 || grade > 100) {
            throw new RuntimeException("成绩需为 0-100");
        }
        enrollmentRepository.updateGrade(id, grade);
    }
}
