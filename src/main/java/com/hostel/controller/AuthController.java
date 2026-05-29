package com.hostel.controller;

import com.hostel.model.User;
import com.hostel.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired private UserRepository userRepository;

    @GetMapping("/")
    public String showLogin() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        return userRepository.findByUsernameAndPassword(username, password)
                .map(user -> {
                    session.setAttribute("user", user);
                    return "ADMIN".equals(user.getRole()) ? "redirect:/admin/dashboard" : "redirect:/user/dashboard";
                })
                .orElse("redirect:/?error=Invalid+Credentials");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}