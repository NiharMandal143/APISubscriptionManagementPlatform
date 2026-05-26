package com.example.PlanMeter.controller;

import com.example.PlanMeter.entity.AppUser;
import com.example.PlanMeter.entity.Role;
import com.example.PlanMeter.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {

        AppUser user = authService.login(username, password);

        if (user == null) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }

        session.setAttribute("loggedInUser", user);

        if (user.getRole() == Role.ADMIN) {
            return "redirect:/admin/dashboard";
        }

//        return "redirect:/user/dashboard";
        return "redirect:/user/dashboard?userId=basic_user";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}