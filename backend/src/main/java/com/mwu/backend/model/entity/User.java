package com.mwu.backend.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = false, length = 50)
    private String userAccount;
    @Column(nullable = true, unique = true)
    private String userName;

    private String password;

    private String avatarUrl = "https://www.wisemoneythoughts.com/wp-content/uploads/2025/06/ai-generated-picture-of-a-tiger-walking-in-the-forest-photo.jpg";
    private String email;

    @Column(nullable = false)
    private String userRole = "USER";

    // @ManyToMany, @OneToMany,  @OneToOne
    // group(id, users, channels(table, topics, id, users, messages))

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Message> messageList;
    @ManyToMany(mappedBy = "userList")
    private List<Group> groupList;

    private List<Long> GroupIds;


    // friend (id, users, messages)
   /*
    @OneToMany(mappedBy = "user" )
    private List<Friend> friendList;

    @OneToMany(mappedBy = "friendUser" )
    private List<Friend> friendUserList;

    @OneToMany(mappedBy = "friend")
    private List<Friend> friends;


    */

    private List<Long> friendIds;

    // message(group channel message, friend message)


    private List<Long> messageIds;

    @Column(name="create_time")
    @CreationTimestamp
    private LocalDateTime createAt;

    @Column(name="update_time")
    @UpdateTimestamp
    private LocalDateTime updateAt;




}
