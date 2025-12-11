package com.backend.university.controller;

import com.backend.university.dto.RegisterRequestDto;
import com.backend.university.dto.RegisterResponseDto;
import com.backend.university.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.backend.university.entity.User;
@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public RegisterResponseDto register(@Validated @RequestBody RegisterRequestDto requestDto) {

        User user = authService.register(requestDto.getEmail(), requestDto.getPassword());
       return new RegisterResponseDto(requestDto.getEmail(), "Kullanıcı başarılı bir şekilde kaydedildi.");
    }
}
