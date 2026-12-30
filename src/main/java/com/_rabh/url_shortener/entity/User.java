package com._rabh.url_shortener.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable=false)
    private Long id;

    @Column(name = "email",nullable=false)
    private String email;

    @Column(name = "password_hash",nullable=false)
    private String passwordHash;

    @CreationTimestamp
    @Column(name = "created_at",nullable=false)
    private LocalDateTime createdAt;


}
