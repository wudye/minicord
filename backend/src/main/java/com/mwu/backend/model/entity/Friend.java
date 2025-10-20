package com.mwu.backend.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name= "friends")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Friend {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;


    /*

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "friend_user_id")
    private User friendUser;

    @ManyToOne
    private User friend;
     */

    private Long userId1;
    private Long userId2;

    @Column(name="create_time")
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(name="update_time")
    @UpdateTimestamp
    private LocalDateTime updateAt;
}
