package com.mwu.backend.model.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupDTO {

    private Long id;
    private String groupName;
    private String ownerId;
    private String ownerName;
    private String channelList;
    private String userList;
    private String createAt;
    private String updateAt;


}
