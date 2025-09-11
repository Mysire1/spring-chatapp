package com.example.springchatapp.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import com.example.springchatapp.entities.Status;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class UserDto {
    private String username;
    private String fullname;
    private Status status;
}
