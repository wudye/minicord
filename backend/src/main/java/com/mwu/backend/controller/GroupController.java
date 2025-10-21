package com.mwu.backend.controller;

import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/api/group")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    //crud for group
    @PostMapping("/create")
    public ResponseEntity<GroupDTO> createGroup(@RequestParam String groupName) {


        System.out.println("GroupController.createGroup ==" + groupName);
        return ResponseEntity.ok(groupService.createGroup(groupName));

    }


    @GetMapping("/get")
    public ResponseEntity<Page<GroupDTO>> getOnePageGroups(@RequestParam(name = "pageNum") int pageNum,  @RequestParam(name = "pageSize") int pageSize) {

        return ResponseEntity.ok(groupService.getOnePageGroups(pageNum, pageSize));
    }

    @PostMapping("/update")
    public String updateGroup() {
        System.out.println("GroupController.updateGroup");
        return "Group update success";
    }

    @PostMapping("/delete")
    public String deleteGroup() {
        System.out.println("GroupController.deleteGroup");
        return "Group delete success";
    }

    @GetMapping("/all")
    public String getAll() {
        System.out.println("GroupController.getAllGroups");
        return "All groups info";
    }
}
