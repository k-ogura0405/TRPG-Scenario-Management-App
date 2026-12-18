package com.example.trpgscenariomanagementapp.controller;

import com.example.trpgscenariomanagementapp.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String home(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        model.addAttribute("displayName", userDetails != null ? userDetails.getDisplayName() : "");
        model.addAttribute("username", userDetails != null ? userDetails.getUsername() : "");
        return "home";
    }
}