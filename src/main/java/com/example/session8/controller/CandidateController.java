package com.example.session8.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.session8.model.dto.CandidateDTO;
import com.example.session8.service.CandidateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/apply")
    public ResponseEntity<String> apply(@Valid @RequestPart("candidate") CandidateDTO candidateDTO,
    @RequestPart("cv") MultipartFile cv) throws Exception {
        String cvFileName = candidateService.applyJob(candidateDTO, cv);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body("Ứng tuyển thành công! Hệ thống đã lưu CV: " + cvFileName);
    }

}
