package com.practiseapp.userservice.mapper;

import com.practiseapp.userservice.dto.UserDto;
import com.practiseapp.userservice.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(source = "email", target = "email")
    UserDto userToUserDto(User user);

    @Mapping(source = "email", target = "email")
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User userDtoToUser(UserDto userDto);
}
