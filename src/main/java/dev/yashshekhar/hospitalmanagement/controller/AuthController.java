package dev.yashshekhar.hospitalmanagement.controller;

import dev.yashshekhar.hospitalmanagement.dto.LoginRequestDto;
import dev.yashshekhar.hospitalmanagement.dto.LoginResponseDto;
import dev.yashshekhar.hospitalmanagement.dto.SignupRequestDto;
import dev.yashshekhar.hospitalmanagement.dto.SignupResponseDto;
import dev.yashshekhar.hospitalmanagement.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignupRequestDto signupRequestDto) {
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
