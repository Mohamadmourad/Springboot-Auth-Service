package com.mourad511.auth_service.module;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Table(name = "users")
@Entity @Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class UserEntity extends BaseEntity {
    @Id
    private UUID id;

    private String username;

    private String email;

    private String password;
}
