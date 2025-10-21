package com.mwu.backend.model.entity;

import com.mwu.backend.model.enums.MessageTypes;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name= "messages")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Message {

    @Id
    @GeneratedValue(strategy =  jakarta.persistence.GenerationType.IDENTITY)
    private Long id;


    private String content;

    private Long senderId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private Long receiverId; // if private message
    @Enumerated(EnumType.STRING)
    private MessageTypes messageType;

    // if from group
    private Long groupId;

    // group channel id
    private Long channelId;



    @Column(name="create_time")
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(name="update_time")
    @UpdateTimestamp
    private LocalDateTime updateAt;
}
