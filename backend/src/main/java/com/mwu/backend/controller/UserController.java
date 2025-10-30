package com.mwu.backend.controller;

import com.mwu.backend.model.DTO.UserDTO;
import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.requests.UpdateUser;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;
import com.mwu.backend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        System.out.println("UserController.getUserProfile111111111111111111111111111");
        return "User profile info";
    }
    @PostMapping("/updateUserSave")
    private ResponseEntity<?> updateUser(@RequestBody UpdateUser userDTO) {
        System.out.println("UserController.updateUser2222222222222222222222222222");
        userService.update(userDTO);
        return ResponseEntity.ok("User update success");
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


    @GetMapping("/oauthToken")
    public ResponseEntity<LoginResponse> oauthToken(HttpServletRequest request) {
        System.out.println("11111111111111111111111111111UserController.oauthToken");
        HttpSession session = request.getSession();
        if (session != null) {
            String name = (String) session.getAttribute("account");
            String accessToken = (String) session.getAttribute("accessToken");
            String refreshToken = (String) session.getAttribute("refreshToken");
            Map<String, String> tokenMap = new HashMap<>();
            tokenMap.put("accessToken", accessToken);
            tokenMap.put("refreshToken", refreshToken);
            System.out.println("UserController.oauthToken" + tokenMap);

            System.out.println("UserController.oauthToken name=" + name);
            UserDTO userDTO = userService.findByUserName(name);

            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setAccessToken(accessToken);
            loginResponse.setRefreshToken(refreshToken);
            loginResponse.setUserId(userDTO.getUserId());
            loginResponse.setUserName(userDTO.getUserName());
            loginResponse.setUserAccount(userDTO.getUserAccount());
            loginResponse.setAvatarUrl(userDTO.getAvatarUrl());
            loginResponse.setEmail(userDTO.getEmail());
            return ResponseEntity.ok(loginResponse);


        }
        throw new IllegalStateException("No session found");

    }


    @GetMapping("/getCurrentUser")
    public ResponseEntity<UserDTO> getCurrentUser() {


        return ResponseEntity.ok(userService.getCurrentUser());
    }

    @GetMapping("/getCurrentUser2")
    public ResponseEntity<UserDTO> getCurrentUser2() {


        System.out.println("0000000000000000000000000");
        return ResponseEntity.ok(userService.getCurrentUser());
    }

}
