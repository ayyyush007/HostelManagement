package com.hostelmanagement.controller;

import com.hostelmanagement.dto.RegisterDto;
import com.hostelmanagement.service.UserService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new RegisterDto());
        return "auth/register";
    }

    // HANDLE REGISTRATION
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("user") RegisterDto dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "auth/register";
        }

        userService.registerUser(dto);
        return "redirect:/login";
    }
}