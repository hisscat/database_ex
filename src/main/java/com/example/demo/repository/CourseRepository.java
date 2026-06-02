package com.example.demo.repository;

import com.example.demo.dto.CourseVO;
import com.example.demo.entity.Course;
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
public class CourseRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String JOIN_SELECT = """
        SELECT c.id, c.name, c.hours, c.teacher_id AS teacherId, c.lab_id AS labId,
               c.time, c.capacity, c.created_at AS createdAt,
               u.name AS teacherName, l.name AS labName
        FROM courses c
        LEFT JOIN users u ON c.teacher_id = u.id
        LEFT JOIN labs l ON c.lab_id = l.id
        """;

    public List<CourseVO> findAllWithJoin() {
        return jdbcTemplate.query(JOIN_SELECT + "ORDER BY c.id", new BeanPropertyRowMapper<>(CourseVO.class));
    }

    public CourseVO findByIdWithJoin(Long id) {
        String sql = JOIN_SELECT + "WHERE c.id = ?";
        List<CourseVO> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(CourseVO.class), id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<CourseVO> findByTeacherIdWithJoin(Long teacherId) {
        String sql = JOIN_SELECT + "WHERE c.teacher_id = ? ORDER BY c.id";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(CourseVO.class), teacherId);
    }

    public Course insert(Course course) {
        String sql = "INSERT INTO courses (name, hours, teacher_id, lab_id, time, capacity) VALUES (?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, course.getName());
            ps.setInt(2, course.getHours());
            if (course.getTeacherId() != null) ps.setLong(3, course.getTeacherId());
            else ps.setNull(3, java.sql.Types.BIGINT);
            if (course.getLabId() != null) ps.setLong(4, course.getLabId());
            else ps.setNull(4, java.sql.Types.BIGINT);
            ps.setString(5, course.getTime());
            ps.setInt(6, course.getCapacity());
            return ps;
        }, keyHolder);
        course.setId(keyHolder.getKey().longValue());
        return course;
    }

    public int update(Course course) {
        String sql = "UPDATE courses SET name=?, hours=?, teacher_id=?, lab_id=?, time=?, capacity=? WHERE id=?";
        return jdbcTemplate.update(sql,
                course.getName(), course.getHours(),
                course.getTeacherId(), course.getLabId(),
                course.getTime(), course.getCapacity(), course.getId());
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM courses WHERE id = ?", id);
    }
}
