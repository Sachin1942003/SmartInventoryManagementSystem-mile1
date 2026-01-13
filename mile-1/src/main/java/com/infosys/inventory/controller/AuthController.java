package com.infosys.inventory.controller;

import com.infosys.inventory.dto.LoginRequest;
import com.infosys.inventory.dto.SignupRequest;
import com.infosys.inventory.model.User;
import com.infosys.inventory.security.JwtUtil;
import com.infosys.inventory.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        userService.register(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        User user = userService.findByEmail(request.getEmail());

        if (user != null && encoder.matches(request.getPassword(), user.getPassword())) {
            return jwtUtil.generateToken(user.getEmail(), user.getRole());
        }

        return "Invalid credentials";
    }
}