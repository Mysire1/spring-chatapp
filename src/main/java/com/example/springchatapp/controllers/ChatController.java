package com.example.springchatapp.controllers;

import com.example.springchatapp.dtos.ChatMessageDto;
import com.example.springchatapp.entities.ChatMessageEntity;
import com.example.springchatapp.entities.ChatNotificationEntity;
import com.example.springchatapp.services.ChatMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ChatMessageService chatMessageService;

    @GetMapping("/messages/{senderId}/{recipientId")
    public ResponseEntity<List<ChatMessageEntity>> findChatMessages(@PathVariable("senderId") String senderId,
                                                                    @PathVariable("recipientId") String recipientId) {

    return  new ResponseEntity<>(chatMessageService.findChatMessages(senderId, recipientId), HttpStatus.OK);
    }

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessageDto chatMessageDto) {
        ChatMessageEntity savedChatMessage = chatMessageService.saveChatMessage(chatMessageDto);
        simpMessagingTemplate.convertAndSendToUser(savedChatMessage.getRecipientId(), "/queue/chat",
                ChatNotificationEntity
                        .builder()
                        .id(savedChatMessage.getId())
                        .senderId(savedChatMessage.getSenderId())
                        .recipientId(savedChatMessage.getRecipientId())
                        .content(savedChatMessage.getContent())
                        .build());
    }
}
