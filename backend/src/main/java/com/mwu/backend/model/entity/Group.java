package com.mwu.backend.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name= "chat_groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // TODO test lazy loading, add users to group, do not add group to user then fetch users from group
    @ManyToMany
    @JoinTable(
            name = "group_users",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonIgnore
    private List<User> userList;

    private List<Long> userIds;

    @Column(nullable = false, unique = true)
    private String groupName;

    @OneToMany(mappedBy = "group")
    @JsonIgnore
    private List<Channel> channelList;
    @Column(name="create_time")
    @CreationTimestamp
    private LocalDateTime createAt;
    private String ownerName;
    private String ownerId;


    @Column(name="update_time")
    @UpdateTimestamp
    private LocalDateTime updateAt;


}
