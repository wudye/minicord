package com.mwu.backend.controller;

import com.mwu.backend.service.FriendService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/friend")
@RequiredArgsConstructor
public class FriendController {

    private final FriendService friendService;

    //crud for friend
    @GetMapping("/add")
    public ResponseEntity<?> addFriend(@RequestParam String friendName) {
        try {
            friendService.addFriend(friendName);
            return ResponseEntity.status(HttpStatus.OK).body("Friend added successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error adding friend: " + e.getMessage());
        }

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
