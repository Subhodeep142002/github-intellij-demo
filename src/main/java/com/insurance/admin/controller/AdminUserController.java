package com.insurance.admin.controller;

import com.insurance.admin.dto.UserSummaryResponse;
import com.insurance.admin.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {
    @Autowired
    private AdminUserService adminUserService;


    @GetMapping("/summary")
    public ResponseEntity<List<UserSummaryResponse>> getAllUserSummaries() {
        return ResponseEntity.ok(adminUserService.getAllUserSummaries());
    }


    @GetMapping("/summary/{userId}")
    public ResponseEntity<UserSummaryResponse> getUserSummaryById(@PathVariable Long userId) {
        return ResponseEntity.ok(adminUserService.getUserSummaryById(userId));
    }
}