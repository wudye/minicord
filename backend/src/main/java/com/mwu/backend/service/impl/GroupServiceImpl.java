package com.mwu.backend.service.impl;

import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.model.entity.User;
import com.mwu.backend.model.mapper.GroupMapper;
import com.mwu.backend.repository.GroupRepository;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        String ownerId = String.valueOf(user.getId());

        GroupDTO groupDTO = new GroupDTO();
        groupDTO.setGroupName(groupName);

        Group group = new Group();

        group.setGroupName(groupDTO.getGroupName());

        group.setOwnerId(ownerId);
        group.setOwnerName(username);
        group.setChannelList(new ArrayList<>());
        List<User> userList = new ArrayList<>();
        userList.add(user);
        List <Group>  groupList = user.getGroupList();
        groupList.add(group);
        user.setGroupList(groupList);

        group.setUserList(userList);

        List<Long> userIds = new ArrayList<>();
        userIds.add(user.getId());
        group.setUserIds(userIds);


        Long groupId =  groupRepository.save(group).getId();
        List<Long> groupIds = user.getGroupIds();
        groupIds.add(groupId);
        user.setGroupIds(groupIds);
       //userRepository.save(user);
        groupDTO.setId(groupId);
        groupDTO.setOwnerId(ownerId);
        groupDTO.setOwnerName(username);
        groupDTO.setCreateAt(group.getCreateAt().toString());
        groupDTO.setUpdateAt(group.getUpdateAt().toString());
        if (group.getUserList().isEmpty()) groupDTO.setUserList(new ArrayList<>());
        groupDTO.setUserList(group.getUserList());
        if (group.getChannelList().isEmpty()) groupDTO.setChannelList(new ArrayList<>());
        groupDTO.setChannelList(group.getChannelList());
        groupDTO.setUserIds(group.getUserIds());
        return groupDTO;
    }



    // only for admin to get all groups
    @Override
    public Page<GroupDTO> adminGetOnePageGroups(int pageNum, int pageSize) {

        /*


         */

        Pageable pageable = PageRequest.of(pageNum - 1,  pageSize);
        Page<Group> page = groupRepository.findAll(pageable);
        List<GroupDTO> groupDTOS = page.getContent().stream()
                .map(GroupMapper::toDTO)
                .toList();
        Page<GroupDTO> pageDTO = new PageImpl<>(groupDTOS, pageable, page.getTotalElements());



        return pageDTO;
    }

    @Override
    public Page<GroupDTO> userGetOnePageGroups(int pageNum, int pageSize) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));


        List<Group> groupList = user.getGroupList();
        List<GroupDTO> groupDTOList = new ArrayList<>();
        for (Group group : groupList) {
            GroupDTO groupDTO = GroupMapper.toDTO(group);
            groupDTOList.add(groupDTO);
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize);
        int start = Math.min((int) pageable.getOffset(), groupDTOList.size());
        int end = Math.min((start + pageable.getPageSize()),  groupDTOList.size());

        Page<GroupDTO> page = new PageImpl<>(groupDTOList.subList(start, end), pageable, groupDTOList.size());
        return page;
    }

    @Override
    public GroupDTO getOneGroup(String groupName) {

        System.out.println("GroupServiceImpl.getOneGroup ==" + groupName);
        // find group by group name
        Optional<Group> group = groupRepository.findByGroupName(groupName);


        if (group.isEmpty()) {
            throw new IllegalArgumentException("Group not found");
        }
        Group foundGroup = group.get();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));


        // check if the user is in the group

        List<User> userList = foundGroup.getUserList();
        if (userList.contains(user)) {
            return GroupMapper.toDTO(foundGroup);
        }



        // if not in the group, add the user to the group

        userList.add(user);
        foundGroup.setUserList(userList);
        List<Long> userIds = foundGroup.getUserIds();
        userIds.add(user.getId());
        foundGroup.setUserIds(userIds);
        groupRepository.save(foundGroup);
        return GroupMapper.toDTO(foundGroup);
    }

    @Override
    public List<String> getUsersAllGroupName(String groupName) {
        Optional<Group> group = groupRepository.findByGroupName(groupName);
        if (group.isEmpty()) {
            throw new IllegalArgumentException("Group not found");
        }
        List<User> userList = group.get().getUserList();
        List<String> userNames = new ArrayList<>();
        for (User user : userList) {
            userNames.add(user.getUserName());
        }
        return userNames;

    }

}