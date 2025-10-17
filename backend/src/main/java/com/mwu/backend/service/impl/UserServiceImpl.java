package com.mwu.backend.service.impl;

import com.mwu.backend.exceptions.UserControllerException;
import com.mwu.backend.model.entity.User;
import com.mwu.backend.model.responses.RegistUser;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void registAndCreateUser(RegistUser user) {
        if (user == null) {
            throw new UserControllerException("User data is null in UserServiceImpl registAndCreateUser");
        }
        String userName = user.getUserName();
        if (userName == null || userName.isEmpty()) {
            throw new UserControllerException("UserName is null or empty in UserServiceImpl registAndCreateUser");
        }

        if (userRepository.existsByUserName(userName)) {
            throw new UserControllerException("User already exists with userName: " + userName);
        }

        String password = user.getPassword();
        if (password == null || password.isEmpty()) {
            throw new UserControllerException("Password is null or empty in UserServiceImpl registAndCreateUser");
        }

        String encodePassword = passwordEncoder.encode(password);

        User user1 = new User();
        user1.setUserName(userName);
        user1.setPassword(encodePassword);
        user1.setUserAccount(user.getUserAccount());
        user1.setEmail(user.getEmail());
        userRepository.save(user1);


    }
}
