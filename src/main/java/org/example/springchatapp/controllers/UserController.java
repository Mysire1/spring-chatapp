package org.example.springchatapp.controllers;

import lombok.RequiredArgsConstructor;
import org.example.springchatapp.dtos.UserDto;
import org.example.springchatapp.entities.UserEntity;
import org.example.springchatapp.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/connected")
    public ResponseEntity<List<UserEntity>> findConnectedUsers() {
        return ResponseEntity.ok(userService.findConnectedUsers());
    }

    @MessageMapping("/user.addUser")
    @SendTo("/user/topic")
    public UserDto addUser(@Payload UserDto userDto) {
        userService.saveUser(userDto);
        return userDto;
    }

    @MessageMapping("/user.disconnectUser")
    @SendTo("/user/topic")
    public UserDto disconnectUser(@Payload UserDto userDto) {
        userService.disconnectUser(userDto);
        return userDto;
    }

}
