package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.Lab;
import com.example.demo.repository.LabRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/labs")
@RequiredArgsConstructor
public class LabController {

    private final LabRepository labRepository;

    @GetMapping
    public ApiResponse<List<Lab>> list() {
        return ApiResponse.ok(labRepository.findAll());
    }
}
