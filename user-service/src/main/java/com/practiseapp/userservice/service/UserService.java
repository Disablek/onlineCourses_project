package com.practiseapp.userservice.service;

import com.practiseapp.userservice.dto.UserDto;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    public UserDto getUserByEmail(String email);

    public UserDto CreateUser(UserDto userDto);
}
