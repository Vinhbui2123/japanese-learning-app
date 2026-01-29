package com.learning.japanese.controller;

import com.learning.japanese.dto.response.ApiResponse;
import com.learning.japanese.model.User;
import com.learning.japanese.repository.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final UserRepository userRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardData>> getDashboard() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        DashboardData data = new DashboardData();
        data.setUsername(user.getUsername());
        data.setCurrentStreak(user.getCurrentStreak());
        data.setLastStudyDate(user.getLastStudyDate() != null ? user.getLastStudyDate().toString() : "Never");

        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @GetMapping("/streak")
    public ResponseEntity<ApiResponse<Integer>> getStreak() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(ApiResponse.success(user.getCurrentStreak()));
    }

    @Data
    public static class DashboardData {
        private String username;
        private Integer currentStreak;
        private String lastStudyDate;
    }
}
