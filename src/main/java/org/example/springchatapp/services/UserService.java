package org.example.springchatapp.services;

import lombok.RequiredArgsConstructor;
import org.example.springchatapp.dtos.UserDto;
import org.example.springchatapp.entities.Status;
import org.example.springchatapp.mappers.UserMapper;
import org.example.springchatapp.repository.UserRepository;
import org.example.springchatapp.entities.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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
