package com.leetcode.api.controller;

import com.leetcode.api.dto.UserProfileResponse;
import com.leetcode.api.server.LeetCodeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leetcode")
public class LeetCodeController {

    private final LeetCodeService service;

    public LeetCodeController(LeetCodeService service) {
        this.service = service;
    }

    @GetMapping("/{username}")
    public UserProfileResponse getUser(@PathVariable String username) {
        return service.fetchUserProfile(username);
    }
}
