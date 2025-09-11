package com.example.springchatapp.dtos;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessageDto {
    private String id;
    private String senderId;
    private String recipientId;
    private String content;
    private String chatRoomId;
    private Date timestamp;
}
