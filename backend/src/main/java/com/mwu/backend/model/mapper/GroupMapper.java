package com.mwu.backend.model.mapper;


import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;

public class GroupMapper {

    public static GroupDTO toDTO(Group group) {
        GroupDTO groupDTO = new GroupDTO();
        groupDTO.setId(group.getId());
        groupDTO.setGroupName(group.getGroupName());
        groupDTO.setOwnerId(group.getOwnerId());
        groupDTO.setOwnerName(group.getOwnerName());
        groupDTO.setCreateAt(group.getCreateAt().toString());
        groupDTO.setUpdateAt(group.getUpdateAt().toString());
        groupDTO.setUserList(group.getUserList().toString());
        groupDTO.setChannelList(group.getChannelList().toString());
        return groupDTO;
    }
}
