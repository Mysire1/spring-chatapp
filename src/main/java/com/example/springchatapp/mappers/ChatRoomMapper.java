package com.example.springchatapp.mappers;

import com.example.springchatapp.dtos.ChatRoomDto;
import com.example.springchatapp.entities.ChatRoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.data.jpa.repository.JpaRepository;

@Mapper(componentModel = "spring")
public interface ChatRoomMapper {
    ChatRoomMapper INSTANCE = Mappers.getMapper(ChatRoomMapper.class);

    ChatRoomEntity toEntity(ChatRoomDto chatRoomDto);
    ChatRoomDto toDto(ChatRoomEntity chatRoomEntity);
}
