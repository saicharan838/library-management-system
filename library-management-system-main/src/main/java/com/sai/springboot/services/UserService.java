package com.sai.springboot.services;

import com.sai.springboot.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto userDto);
    List<UserDto> getUsers();

}
