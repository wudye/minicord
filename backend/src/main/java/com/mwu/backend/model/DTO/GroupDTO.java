package com.mwu.backend.model.DTO;

import com.mwu.backend.model.entity.Channel;
import com.mwu.backend.model.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GroupDTO {

    private Long id;
    private String groupName;
    private String ownerId;
    private String ownerName;
    private List<Channel> channelList;
    private List<User> userList;
    private List<Long> userIds;
    private String createAt;
    private String updateAt;


}
