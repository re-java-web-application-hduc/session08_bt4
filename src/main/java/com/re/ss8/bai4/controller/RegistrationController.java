package com.re.ss8.bai4.controller;

import com.re.ss8.bai4.dto.UserRegistrationDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {


    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        model.addAttribute("user", new UserRegistrationDto());
        return "registration-form";
    }


    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("user") UserRegistrationDto userDto,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            System.out.println("Có lỗi đăng ký: " + bindingResult.getAllErrors());
            return "registration-form";
        }


        return "redirect:/register-success";
    }
}