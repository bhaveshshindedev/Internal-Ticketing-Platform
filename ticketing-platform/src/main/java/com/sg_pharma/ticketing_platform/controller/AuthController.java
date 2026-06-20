package com.sg_pharma.ticketing_platform.controller;

import com.sg_pharma.ticketing_platform.dto.AuthResponseDTO;
import com.sg_pharma.ticketing_platform.dto.LoginRequestDTO;
import com.sg_pharma.ticketing_platform.dto.RegisterRequestDTO;
import com.sg_pharma.ticketing_platform.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequestDTO dto
    ) {

        return ResponseEntity.ok(
                authService.register(dto)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @RequestBody LoginRequestDTO dto
    ) {

        return ResponseEntity.ok(
                authService.login(dto)
        );
    }

}