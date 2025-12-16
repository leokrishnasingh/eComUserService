package com.krishna.ecomuserservice.controllers;

import com.krishna.ecomuserservice.dtos.LoginDto;
import com.krishna.ecomuserservice.dtos.UserDto;
import com.krishna.ecomuserservice.dtos.UserSessionDto;
import com.krishna.ecomuserservice.models.User;
import com.krishna.ecomuserservice.services.UserServiceImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserServiceImpl userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/isalive")
    public String isalive() {
        return "service is running";
    }

    @PostMapping("/signup")
    public String signUp(@RequestBody UserDto userDto) {
        User user = User.from(userDto);
        return userService.signup(user);
    }

    @GetMapping("/login")
    public String login(@RequestBody LoginDto loginDto) {
        return userService.login(loginDto.getEmail(), loginDto.getPassword());
    }

    @GetMapping("/validate/{token}")
    public User validate(@PathVariable("token") String token) {
        return userService.validate(token);
    }
}
