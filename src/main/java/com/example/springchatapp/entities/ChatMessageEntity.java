package com.example.springchatapp.entities;

import com.example.springchatapp.controllers.MessageType;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessageEntity {
    private String id;
    private String senderId;
    private String recipientId;
    private String content;
    private String chatRoomId;
    private Date timestamp;
}
