package com.mwu.backend.service.impl;

import com.mwu.backend.model.entity.Friend;
import com.mwu.backend.model.entity.User;
import com.mwu.backend.repository.FriendRepository;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.service.FriendService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendServiceImpl implements FriendService {

    private final FriendRepository friendRepository;
    private final UserRepository userRepository;

    @Override
    public void addFriend(String friendName) {

        Authentication authentication = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User addUser = userRepository.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Long addUserId = addUser.getId();
        // friendName is username
        User user = userRepository.findByUserName(friendName)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // check if user exists
        Long userId = user.getId();

        // check if already friends

        if (friendRepository.existsFriendByUserId1AndUserId2(addUserId, userId)
                || friendRepository.existsFriendByUserId1AndUserId2(userId, addUserId)
        ) {
              throw new RuntimeException("Alreadyfriends");
        }

        Friend friend = new Friend();
        friend.setUserId1(addUserId);
        friend.setUserId2(userId);
        friendRepository.save(friend);
        List<Long> friendIds = addUser.getFriendIds();
        if (friendIds == null) {
            friendIds = new java.util.ArrayList<>();
        }
        friendIds.add(userId);
        addUser.setFriendIds(friendIds);
        userRepository.save(addUser);
        List<Long> friendIds2 = user.getFriendIds();
        if (friendIds2 == null) {
            friendIds2 = new java.util.ArrayList<>();

        }
        friendIds2.add(addUserId);
        user.setFriendIds(friendIds2);
        userRepository.save(user);

    }
}
