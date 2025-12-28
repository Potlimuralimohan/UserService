package com.example.UserServicenov24.Dtos;

import com.example.UserServicenov24.Models.Role;
import com.example.UserServicenov24.Models.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponseDto {
    private String name;
    private String email;
    private List<Role> roleList;


    //converter
    public static UserResponseDto from(User user){
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setName(user.getName());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setRoleList(user.getRoles());

        return userResponseDto;
    }
}
