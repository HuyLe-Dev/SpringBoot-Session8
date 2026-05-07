package com.example.session8.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.session8.service.FileService;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadAvatar(@RequestParam("image") MultipartFile file) {
        try {
            // Gọi Service để lưu file
            String savedFileName = fileService.saveFile(file);
            return ResponseEntity.ok("Upload thành công! Tên file: " + savedFileName);
        } catch (Exception e) {
            // Nếu có lỗi (VD: không tìm thấy thư mục, lỗi quyền ổ cứng...)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Upload thất bại: " + e.getMessage());
        }
    }
}
