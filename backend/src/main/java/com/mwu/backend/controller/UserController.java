package com.mwu.backend.controller;

import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;
import com.mwu.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @PostMapping("/register")
    public String  registAndCreteUser(@RequestBody RegistUser user) {

        System.out.println("UserController.registAndCreteUser");
        userService.registAndCreateUser(user);
        return "User regist success";

    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {


        return ResponseEntity.ok(userService.login(request));
    }

    @GetMapping("/get/groups")
    public ResponseEntity<List<String>> getUserGroupName() {
        return ResponseEntity.ok(userService.getUserGroupName());
    }

    @GetMapping("/get/groupIds")
    public ResponseEntity<List<Long>> getUserGroupIds() {
        return ResponseEntity.ok(userService.getUserGroupNameInGroupIds());
    }



    //crud for user

    // get the user profile info the current login user,  send to the groupList, friendList
    // give the frontend pageable type info
    @GetMapping("")
    private String getUserProfile() {
        System.out.println("UserController.getUserProfile");
        return "User profile info";
    }
    private String updateUser() {
        System.out.println("UserController.updateUser");
        return "User update success";
    }


    // only admin can delete user
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        System.out.println("UserController.deleteUser");
        return "User delete success";
    }


    // only admin can check all users and all groups, friend list
    // pageable type return  type
    @GetMapping("/all")
    public String getAll() {
        System.out.println("UserController.getAllUsers");
        return "Get all users success";
    }

}
