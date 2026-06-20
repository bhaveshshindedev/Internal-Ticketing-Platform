package com.sg_pharma.ticketing_platform.service;

import com.sg_pharma.ticketing_platform.repository.UserRepository;
import com.sg_pharma.ticketing_platform.dto.AuthResponseDTO;
import com.sg_pharma.ticketing_platform.dto.LoginRequestDTO;
import com.sg_pharma.ticketing_platform.dto.RegisterRequestDTO;
import com.sg_pharma.ticketing_platform.entity.User;
import com.sg_pharma.ticketing_platform.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public String register(
            RegisterRequestDTO dto
    ) {

        if(userRepository.existsByEmail(dto.getEmail())){
            throw new RuntimeException(
                    "Email already exists");
        }

        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(
                        passwordEncoder.encode(
                                dto.getPassword()))
                .role(dto.getRole())
                .build();

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public AuthResponseDTO login(
            LoginRequestDTO dto
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );

        String token =
                jwtService.generateToken(
                        dto.getEmail());

        return new AuthResponseDTO(
                token,
                "Login Successful"
        );
    }

}