package com.mwu.backend.service;

import com.mwu.backend.model.DTO.GroupDTO;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

public interface GroupService {
    GroupDTO createGroup(String groupName);




    Page<GroupDTO> getOnePageGroups(int pageNum, int pageSize);
}
