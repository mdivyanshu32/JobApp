package com.divyansh.JobApp.controller;

import com.divyansh.JobApp.model.User;
import com.divyansh.JobApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegistration(@ModelAttribute User user, RedirectAttributes redirectAttributes, Model model) {
        if (userService.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Username '" + user.getUsername() + "' is already taken.");
            return "register";
        }
        boolean success = userService.registerUser(user);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "Registration successful! Please login.");
            return "redirect:/login";
        } else {
            model.addAttribute("error", "Registration failed. Please try again.");
            return "register";
        }
    }
}
