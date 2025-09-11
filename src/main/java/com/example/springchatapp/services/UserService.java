package com.example.springchatapp.services;

import lombok.RequiredArgsConstructor;
import com.example.springchatapp.dtos.UserDto;
import com.example.springchatapp.entities.Status;
import com.example.springchatapp.mappers.UserMapper;
import com.example.springchatapp.repository.UserRepository;
import com.example.springchatapp.entities.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public void saveUser(UserDto userDto) {
        UserEntity userEntity = mapper.toEntity(userDto);
        userEntity.setStatus(Status.ONLINE);
        repository.save(userEntity);
    }

    public void disconnectUser(UserDto user) {
        UserEntity userEntity = repository.findById(user.getUsername())
                        .orElseThrow(() -> new RuntimeException("User not found"));
        userEntity.setStatus(Status.OFFLINE);
        repository.save(userEntity);
    }

    public List<UserEntity> findConnectedUsers() {
        return repository.findAllByStatus(Status.ONLINE);
    }

}
