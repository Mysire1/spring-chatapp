package org.example.springchatapp.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
public class UserEntity {
    @Id
    private String username;
    private String fullname;
    private Status status;

}
