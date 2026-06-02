package com.example.demo.repository;

import com.example.demo.dto.EnrollmentVO;
import com.example.demo.entity.Enrollment;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class EnrollmentRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String JOIN_SELECT = """
        SELECT e.id, e.student_id AS studentId, e.course_id AS courseId,
               e.attendance, e.grade, e.created_at AS createdAt,
               u.name AS studentName, u.username AS studentUsername,
               c.name AS courseName, c.time AS courseTime, c.hours AS courseHours,
               l.name AS courseLab, t.name AS teacherName
        FROM enrollments e
        JOIN users u ON e.student_id = u.id
        JOIN courses c ON e.course_id = c.id
        LEFT JOIN labs l ON c.lab_id = l.id
        LEFT JOIN users t ON c.teacher_id = t.id
        """;

    public List<EnrollmentVO> findAllWithJoin() {
        return jdbcTemplate.query(JOIN_SELECT + "ORDER BY e.id", new BeanPropertyRowMapper<>(EnrollmentVO.class));
    }

    public List<EnrollmentVO> findByStudentIdWithJoin(Long studentId) {
        return jdbcTemplate.query(JOIN_SELECT + "WHERE e.student_id = ? ORDER BY e.id",
                new BeanPropertyRowMapper<>(EnrollmentVO.class), studentId);
    }

    public List<EnrollmentVO> findByCourseIdWithJoin(Long courseId) {
        return jdbcTemplate.query(JOIN_SELECT + "WHERE e.course_id = ? ORDER BY e.id",
                new BeanPropertyRowMapper<>(EnrollmentVO.class), courseId);
    }

    public Enrollment insert(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments (student_id, course_id, attendance) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setLong(1, enrollment.getStudentId());
            ps.setLong(2, enrollment.getCourseId());
            ps.setString(3, enrollment.getAttendance());
            return ps;
        }, keyHolder);
        enrollment.setId(keyHolder.getKey().longValue());
        return enrollment;
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM enrollments WHERE id = ?", id);
    }

    public int updateAttendance(Long id, String attendance) {
        return jdbcTemplate.update("UPDATE enrollments SET attendance = ? WHERE id = ?", attendance, id);
    }

    public int updateGrade(Long id, Integer grade) {
        return jdbcTemplate.update("UPDATE enrollments SET grade = ? WHERE id = ?", grade, id);
    }

    public int countByStudentAndCourse(Long studentId, Long courseId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM enrollments WHERE student_id = ? AND course_id = ?",
                Integer.class, studentId, courseId);
        return count != null ? count : 0;
    }

    public int countByCourseId(Long courseId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM enrollments WHERE course_id = ?",
                Integer.class, courseId);
        return count != null ? count : 0;
    }
}
