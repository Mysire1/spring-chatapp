package com.example.springchatapp.services;

import com.example.springchatapp.dtos.ChatMessageDto;
import com.example.springchatapp.dtos.ChatRoomDto;
import com.example.springchatapp.entities.ChatMessageEntity;
import com.example.springchatapp.mappers.ChatMessageMapper;
import com.example.springchatapp.mappers.ChatRoomMapper;
import com.example.springchatapp.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatMessageMapper chatMessageMapper;
    private final ChatRoomService chatRoomService;
    private final ChatRoomMapper chatRoomMapper;

    public ChatMessageEntity saveChatMessage(ChatMessageDto chatMessageDto) {
        var chatRoomOptional = chatRoomService.getChatRoomId(
                chatMessageDto.getSenderId(),
                chatMessageDto.getRecipientId(),
                true
        );

        ChatMessageEntity chatMessageEntity = chatMessageMapper.toEntity(chatMessageDto);

        chatRoomOptional.ifPresent(chatRoomDto -> {
            var chatId = chatRoomDto.getRoomId();
            chatMessageEntity.setId(chatId);
        });
        return chatMessageRepository.save(chatMessageEntity);
    }

    public List<ChatMessageEntity> findChatMessages(String senderId, String recipientId) {
        Optional<ChatRoomDto> chatRoomOptional = chatRoomService.getChatRoomId(senderId, recipientId, false);

        String chatId = chatRoomOptional
                .map(ChatRoomDto::getRoomId)
                .orElse(null);

        if (chatId != null) {
            return chatMessageRepository.findByChatId(chatId);
        }

        return new ArrayList<>();
    }
}
