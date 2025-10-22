package com.mwu.backend.service;

import com.mwu.backend.model.DTO.GroupDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface GroupService {
    GroupDTO createGroup(String groupName);




    Page<GroupDTO> adminGetOnePageGroups(int pageNum, int pageSize);

    Page<GroupDTO> userGetOnePageGroups(int pageNum, int pageSize);

    GroupDTO getOneGroup(String GroupName);

    List<String> getUsersAllGroupName(String groupName);
}
