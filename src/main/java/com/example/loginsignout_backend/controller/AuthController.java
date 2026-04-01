package com.example.loginsignout_backend.controller;

import com.example.loginsignout_backend.dto.SignupRequest;
import com.example.loginsignout_backend.dto.LoginRequest;
import com.example.loginsignout_backend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final HttpRequestHandlerAdapter httpRequestHandlerAdapter;

    public AuthController(UserService userService,
                          AuthenticationManager authenticationManager, HttpRequestHandlerAdapter httpRequestHandlerAdapter) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.httpRequestHandlerAdapter = httpRequestHandlerAdapter;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        Long userId = userService.signup(request);
        return ResponseEntity.ok("회원가입 완료. userId =" + userId);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request,
                                        HttpServletRequest httpServletRequest) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        httpServletRequest.getSession(true);

        return ResponseEntity.ok("로그인 성공: " + authentication.getName());
    }
}
