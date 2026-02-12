package com.practiseapp.userservice.service;

import com.practiseapp.userservice.dto.UserDto;
import com.practiseapp.userservice.mapper.UserMapper;
import com.practiseapp.userservice.model.User;
import com.practiseapp.userservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@NoArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    //private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.getByEmail(email);
        return UserMapper.INSTANCE.userToUserDto(user);
    }
}
