package com.example.springchatapp.mappers;

import org.apache.catalina.User;
import com.example.springchatapp.dtos.UserDto;
import com.example.springchatapp.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(User user);
    UserEntity toEntity(UserDto userDto);
}
