package com.example.UserServicenov24.Dtos;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.web.servlet.ServletRegistration;

@Getter
@Setter
public class SignUpRequestDto {
    private String email;
    private String name;
    private String password;
}
