package com.example.session8.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.session8.model.dto.CandidateDTO;

@Service
public class CandidateService {
    private final FileService fileService;

    public CandidateService(FileService fileService) {
        this.fileService = fileService;
    }

    public String applyJob(CandidateDTO candidateDTO, MultipartFile cv) throws Exception {
        String originalFilename = cv.getOriginalFilename();
        if (originalFilename == null || !originalFilename.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Chỉ chấp nhận hồ sơ định dạng .pdf");
        }

        String savedCvName = fileService.saveFileWithUUID(cv);

        System.out.println("Đã lưu ứng viên: " + candidateDTO.getFullName() + " | Skills: " + candidateDTO.getSkills());

        return savedCvName;
    }
}
