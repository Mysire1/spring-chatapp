package com.example.springchatapp.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRoomDto {
    private String roomId;
    private String senderId;
    private String recipientId;
}
