package com.mwu.backend.service.impl;

import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.repository.GroupRepository;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    @Override
    public GroupDTO createGroup(String groupName) {

        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException("Group name cannot be null or empty");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        String ownerId = String.valueOf(userRepository.findByUserName(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId());

        GroupDTO groupDTO = new GroupDTO();
        groupDTO.setGroupName(groupName);

        Group group = new Group();

        group.setGroupName(groupDTO.getGroupName());

        group.setOwnerId(ownerId);
        group.setOwnerName(username);



        Long groupId =  groupRepository.save(group).getId();

        groupDTO.setId(groupId);
        groupDTO.setOwnerId(ownerId);
        groupDTO.setOwnerName(username);
        groupDTO.setCreateAt(group.getCreateAt().toString());
        groupDTO.setUpdateAt(group.getUpdateAt().toString());
        groupDTO.setUserList(group.getUserList().toString());
        groupDTO.setChannelList(group.getChannelList().toString());
        return groupDTO;
    }
}
