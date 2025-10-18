package com.mwu.backend.controller;

import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;
import com.mwu.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
 }
