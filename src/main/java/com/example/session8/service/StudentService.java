package com.example.session8.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.session8.exception.StudentNotFoundException;

@Service
public class StudentService {
    private final List<Long> mockDb = List.of(1L, 2L, 3L);

    public String getStudentById(Long id) {
        if (!mockDb.contains(id)) {
            throw new StudentNotFoundException("Sinh viên có ID " + id + " không tồn tại!");
        }
        return "Thông tin sinh viên số " + id;
    }
}
