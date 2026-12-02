package org.carpooling.platform.controller;

import lombok.RequiredArgsConstructor;
import org.carpooling.platform.dto.request.UserRequestDTO;
import org.carpooling.platform.entity.User;
import org.carpooling.platform.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserRequestDTO> create(
            @RequestBody UserRequestDTO request
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request));
    }
}
