package com.example.springchatapp.mappers;

import com.example.springchatapp.dtos.ChatMessageDto;
import com.example.springchatapp.entities.ChatMessageEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ChatMessageMapper {
    ChatMessageMapper INSTANCE = Mappers.getMapper(ChatMessageMapper.class);

    ChatMessageEntity entityChatMessageToDto(ChatMessageDto chatMessageDto);
    ChatMessageDto dtoToChatMessageDto(ChatMessageEntity chatMessageEntity);

}
