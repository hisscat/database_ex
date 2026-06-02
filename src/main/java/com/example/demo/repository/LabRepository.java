package com.example.demo.repository;

import com.example.demo.entity.Lab;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class LabRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<Lab> findAll() {
        String sql = "SELECT id, name, capacity, created_at FROM labs";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Lab.class));
    }
}
