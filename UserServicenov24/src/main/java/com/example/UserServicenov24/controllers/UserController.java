package com.example.UserServicenov24.controllers;


import com.example.UserServicenov24.Dtos.LoginRequestDto;
import com.example.UserServicenov24.Dtos.SignUpRequestDto;
import com.example.UserServicenov24.Dtos.UserResponseDto;
import com.example.UserServicenov24.Models.Token;
import com.example.UserServicenov24.Models.User;
import com.example.UserServicenov24.Services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserResponseDto signup(@RequestBody SignUpRequestDto signUpRequestDto){
        User user= userService.signUp(signUpRequestDto.getName(),
                signUpRequestDto.getEmail(),
                signUpRequestDto.getPassword());

        return UserResponseDto.from(user);
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginRequestDto loginRequestDto){
        return userService.login(loginRequestDto.getEmail(),
                loginRequestDto.getPassword());
    }

    @GetMapping("/validate/{token}")
    public UserResponseDto validateToken(@PathVariable String token){
        User user=userService.validateToken(token);
        if(user==null){
            return null;
        }
        return UserResponseDto.from(user);
    }

    /*
    Order
    /create/order
    user id
    payment id;
    InventrySerivice
     */


}
