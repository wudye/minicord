package com.mwu.backend.controller;

import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/group")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    //crud for group
    @PostMapping("/create")
    public ResponseEntity<GroupDTO> createGroup(@RequestParam String groupName) {


        return ResponseEntity.ok(groupService.createGroup(groupName));

    }


    @GetMapping("/get")
    public String getGroup() {
        System.out.println("GroupController.getGroup");
        return "Group info";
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
