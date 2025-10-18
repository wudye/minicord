package com.mwu.backend.security;

import com.mwu.backend.model.entity.User;
import com.mwu.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("000000000000000000000000000000 spring security ");

        Optional<User> user = userRepository.findByUserName(username);
        System.out.println("1111111111111111111111111 spring security ");
        if (user.isEmpty()) {
            throw new UsernameNotFoundException("User not found in the database from UserDetailsServiceImpl given username: " + username);
        }
        User userGet = user.get();
        UserProfileDetails userProfileDetails = new UserProfileDetails();
        userProfileDetails.setUserRole(userGet.getUserRole());
        userProfileDetails.setPassword(userGet.getPassword());
        userProfileDetails.setUserName(username);


        return userProfileDetails;
    }
}
