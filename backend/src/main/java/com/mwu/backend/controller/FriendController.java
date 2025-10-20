package com.mwu.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/friend")
@RequiredArgsConstructor
public class FriendController {


    //crud for friend
    @PostMapping("/add")
    public String addFriend() {
        System.out.println("FriendController.addFriend");
        return "Friend add success";
    }
    @PostMapping("/delete")
    public String deleteFriend() {
        System.out.println("FriendController.deleteFriend");
        return "Friend delete success";
    }

    @GetMapping("/list")
    public String getFriendList() {
        System.out.println("FriendController.getFriendList");
        return "Get friend list success";
    }
}
