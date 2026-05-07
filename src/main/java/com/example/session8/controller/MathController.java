package com.example.session8.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/math")
public class MathController {
    @GetMapping("/devide")
    public ResponseEntity<String> divide(@RequestParam("a") Integer a, @RequestParam("b") Integer b) {
        int result = a / b;
        return ResponseEntity.ok("Kết quả phép chia là: " + result);
    }

}
