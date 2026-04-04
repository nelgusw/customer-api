package com.nelson.customerapi.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nelson.customerapi.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
       @PostMapping("/login")
    public String login(@RequestParam String user, @RequestParam String pass) {

        if ("admin".equals(user) && "1234".equals(pass)) {
            return JwtUtil.generateToken(user);
        }

        throw new RuntimeException("Invalid credentials");
    }
}
