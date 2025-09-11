package com.example.springchatapp.services;

import com.example.springchatapp.dtos.ChatRoomDto;
import com.example.springchatapp.entities.ChatRoomEntity;
import com.example.springchatapp.mappers.ChatRoomMapper;
import com.example.springchatapp.repository.ChatRoomRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ChatRoomService {

    private ChatRoomRepository chatRoomRepository;
    private ChatRoomMapper chatRoomMapper;

    public Optional<ChatRoomDto> getChatRoomId(String senderId,
                                               String recipientId,
                                               boolean createNewRoomIfNotExist) {
        Optional<ChatRoomEntity> chatRoomEntityOptional = chatRoomRepository
                .findBySenderIdAndRecipientId(senderId, recipientId)
                .or(() -> {
                    if (createNewRoomIfNotExist) {
                        var chatId = createChat(senderId, recipientId);
                        return Optional.of(chatId);
                    }
                    return Optional.empty();
                });

        return chatRoomEntityOptional.map(chatRoomMapper::toDto);
    }

        private ChatRoomEntity createChat(String senderId, String recipientId) {
            var chatId = String.format("%s-%s", senderId, recipientId);

            ChatRoomEntity senderRecipient = ChatRoomEntity
                    .builder()
                    .roomId(chatId)
                    .senderId(senderId)
                    .recipientId(recipientId)
                    .build();
            ChatRoomEntity recipientSender = ChatRoomEntity
                    .builder()
                    .roomId(chatId)
                    .senderId(recipientId)
                    .recipientId(senderId)
                    .build();
            chatRoomRepository.save(senderRecipient);
            chatRoomRepository.save(recipientSender);

            return senderRecipient;
        }
}
