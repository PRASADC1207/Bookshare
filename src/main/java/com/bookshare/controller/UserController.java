package com.bookshare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bookshare.model.User;
import com.bookshare.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/student-register")
    public String studentRegisterPage() {
        return "student-register";
    }

    @GetMapping("/student-login")
    public String studentLoginPage() {
        return "student-login";
    }

    @GetMapping("/donor-register")
    public String donorRegisterPage() {
        return "donor-register";
    }

    @GetMapping("/donor-login")
    public String donorLoginPage() {
        return "donor-login";
    }

    @PostMapping("/register-student")
    public String registerStudent(User user) {

        user.setRole("STUDENT");
        userService.saveUser(user);

        return "student-login";
    }

    @PostMapping("/register-donor")
    public String registerDonor(User user) {

        user.setRole("DONOR");
        userService.saveUser(user);

        return "donor-login";
    }
}