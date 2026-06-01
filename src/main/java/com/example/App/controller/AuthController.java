package com.example.App.controller;


import com.example.App.dto.UserRegistrationDto;
import com.example.App.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new UserRegistrationDto("", "", "", ""));
        return "register";
    }


    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") UserRegistrationDto dto,
            BindingResult bindingResult) {

        System.out.println("REGISTER CLICKED");

        System.out.println(bindingResult.getAllErrors());

        if (bindingResult.hasErrors()) {
            return "register";
        }

        userService.registration(dto);

        return "redirect:/login";
    }
}
