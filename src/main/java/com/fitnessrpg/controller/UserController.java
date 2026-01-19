package com.fitnessrpg.controller;

import com.fitnessrpg.dto.response;
import com.fitnessrpg.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<response.ApiResponse<response.UserProfileResponse>> getProfile() {
        response.UserProfileResponse profile = userService.getProfile();
        return ResponseEntity.ok(response.ApiResponse.success(profile));
    }
}
