package com.mwu.backend.controller;

import com.mwu.backend.model.DTO.GroupDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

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


    // only for admin use, get one page groups
    @GetMapping("/get")
    public ResponseEntity<Page<GroupDTO>> adminGetOnePageGroups(@RequestParam(name = "pageNum") int pageNum,  @RequestParam(name = "pageSize") int pageSize) {

        System.out.println("GroupController.adminGetOnePageGroups ==" + pageNum + " pageSize=" + pageSize);
        return ResponseEntity.ok(groupService.adminGetOnePageGroups(pageNum, pageSize));
    }

    @GetMapping("/get/pagegroup")
    public ResponseEntity<Page<GroupDTO>> userGetOnePageGroups(@RequestParam(name = "pageNum") int pageNum,  @RequestParam(name = "pageSize") int pageSize) {

        return ResponseEntity.ok(groupService.userGetOnePageGroups(pageNum, pageSize));
    }


    @GetMapping("/get/users")
    public ResponseEntity<List<String>> getGroupByName(@RequestParam String groupName) {
        System.out.println("GroupController.getGroupByName ==" + groupName);
        return ResponseEntity.ok(groupService.getUsersAllGroupName(groupName));
    }

    // http://localhost:8090/api/group/add/groupName=test2
    @GetMapping("/add/{groupName}")
    public ResponseEntity<GroupDTO> getOneGroup(@PathVariable String groupName) {
        System.out.println("GroupController.getOneGroup ==" + groupName);
        return ResponseEntity.ok(groupService.getOneGroup(groupName));
    }

    // you muse be the owner of the group to update or delete the group
    // or admin can do that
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


}
