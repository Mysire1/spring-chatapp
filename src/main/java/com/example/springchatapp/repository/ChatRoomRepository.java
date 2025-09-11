package com.example.springchatapp.repository;

import com.example.springchatapp.dtos.ChatRoomDto;
import com.example.springchatapp.entities.ChatRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoomEntity, String> {
    Optional<String> findBySenderId(String senderId);
    Optional<ChatRoomEntity> findBySenderIdAndRecipientId(String senderId, String recipientId);
}
