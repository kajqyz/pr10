package com.website.linenshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegistrationController {

    @GetMapping("/register")
    public String redirectToUsers() {
        return "redirect:/users";
    }
}
