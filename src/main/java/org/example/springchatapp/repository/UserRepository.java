package org.example.springchatapp.repository;

import org.example.springchatapp.entities.Status;
import org.example.springchatapp.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
    List<UserEntity> findAllByStatus(Status status);
}
