package com.mwu.backend.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = false, length = 50)
    private String userAccount;
    @Column(nullable = true, unique = true)
    private String userName;

    private String password;

    private String avatarUrl;
    private String email;

    @Column(nullable = false)
    private String userRole = "USER";

    @Column(name="create_time")
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(name="update_time")
    @UpdateTimestamp
    private LocalDateTime updateAt;




}
