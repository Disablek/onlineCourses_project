package com.practiseapp.userservice.service;

import com.practiseapp.userservice.dto.UserDto;
import com.practiseapp.userservice.mapper.UserMapper;
import com.practiseapp.userservice.model.User;
import com.practiseapp.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    //private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.getByEmail(email);
        return UserMapper.INSTANCE.userToUserDto(user);
    }

    @Override
    public UserDto CreateUser(UserDto userDto) {
        User user = userRepository.save(UserMapper.INSTANCE.userDtoToUser(userDto));
        return UserMapper.INSTANCE.userToUserDto(user);
    }
}
