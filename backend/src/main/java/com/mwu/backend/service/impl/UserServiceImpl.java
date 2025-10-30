package com.mwu.backend.service.impl;

import com.mwu.backend.exceptions.UserControllerException;
import com.mwu.backend.model.DTO.UserDTO;
import com.mwu.backend.model.entity.Group;
import com.mwu.backend.model.entity.User;
import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.requests.UpdateUser;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.security.JwtUtils;
import com.mwu.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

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

    @Override
    public LoginResponse login(LoginRequest request) {
        if (request == null) {
            throw new UserControllerException("LoginRequest is null in UserServiceImpl login");
        }

        String userName = request.getUserName();
        String password = request.getPassword();

        Optional<User> user = userRepository.findByUserName(userName);
        if (user.isEmpty()) {
            throw new UserControllerException("User not found in the database from UserServiceImpl given username: " + userName);
        }

        User userGet = user.get();

        // validate password comparison

        if (!passwordEncoder.matches(password,  userGet.getPassword())) {
            throw new UserControllerException("Invalid password for username: " + userName);
        }
        //  generate token
        String accessToken = jwtUtils.generateToken(userName, userGet.getUserRole());
        String refreshToken = jwtUtils.generateRefreshToken(userName, userGet.getUserRole());

//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        userName,
//                        password
//                )
//        );
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userName, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);



        // return response
        LoginResponse response = new LoginResponse();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);
        response.setUserId(String.valueOf(userGet.getId()));
        response.setUserAccount(userGet.getUserAccount());
        response.setEmail(userGet.getEmail());
        response.setUserName(userGet.getUserName());
        response.setAvatarUrl(userGet.getAvatarUrl());
        response.setUserRole(userGet.getUserRole());


        return response;
    }

    @Override
    public List<Long> getUserGroupNameInGroupIds() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> userOptional = userRepository.findByUserName(username);
        if (userOptional.isEmpty()) {
            throw new UserControllerException("User not found in UserServiceImpl getUserGroupName");
        }
        User user = userOptional.get();

        return user.getGroupIds();
    }

    @Override
    public User findByEmail(String email) {

        Optional<User> userOptional = userRepository.findByEmail(email);

        if(userOptional.isPresent()) {
            return userOptional.get();
        }
        return  null;



    }

    @Override
    public UserDTO getCurrentUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        System.out.println("UserServiceImpl.getCurrentUser username: " + username);
        Optional<User> userOptional = userRepository.findByUserName(username);
        if (userOptional.isEmpty()) {
            throw new UserControllerException("User not found in UserServiceImpl getCurrentUser");
        }


        User user = userOptional.get();
        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(String.valueOf(user.getId()));
        userDTO.setUserName(user.getUserName());
        userDTO.setUserAccount(user.getUserAccount());
        userDTO.setAvatarUrl(user.getAvatarUrl());
        userDTO.setEmail(user.getEmail());
        userDTO.setUserRole(user.getUserRole());
        System.out.println("UserServiceImpl.getCurrentUser userDTO: " + userDTO.getAvatarUrl());
        return userDTO;



    }

    @Override
    public UserDTO findByUserName(String name) {
        Optional<User> userOptional = userRepository.findByUserName(name);
        System.out.println("11111111111111111333333333333333311111111 findByUserName" + name);
        if (userOptional.isPresent()) {
            System.out.println("22222222222222222221111111111111111111111111111111findByUserName" + name);
            User user = userOptional.get();
            UserDTO userDTO = new UserDTO();
            System.out.println("user id ===== " + user.getId());
            userDTO.setUserId(String.valueOf(user.getId()));
            userDTO.setUserName(user.getUserName());
            userDTO.setUserAccount(user.getUserAccount());
            userDTO.setAvatarUrl(user.getAvatarUrl());
            userDTO.setEmail(user.getEmail());
            userDTO.setUserRole(user.getUserRole());

            return userDTO;
        }
        return null;
    }

    @Override
    public void save(User user) {
        userRepository.save(user);
    }

    @Override
    public void update(UpdateUser userDTO) {
        if (userDTO == null) {
            throw new UserControllerException("UpdateUser is null in UserServiceImpl update");
        }
        String userAccount = userDTO.getUserName();
        String password = userDTO.getPassword();
        String avatarUrl = userDTO.getAvatarUrl();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        Optional<User> userOptional = userRepository.findByUserName(currentUsername);
        User user = userOptional.get();
        if (userAccount != null && !userAccount.isEmpty()) user.setUserAccount(userAccount);
        if (password != null && !password.isEmpty()) user.setPassword(passwordEncoder.encode(password));
        if (avatarUrl != null && !avatarUrl.isEmpty()) user.setAvatarUrl(avatarUrl);
        userRepository.save(user);
    }

    @Override
    public List<String> getUserGroupName() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> userOptional = userRepository.findByUserName(username);
        if (userOptional.isEmpty()) {
            throw new UserControllerException("User not found in UserServiceImpl getUserGroupName");
        }
        User user = userOptional.get();
        List<String> groupNames = new ArrayList<>();
        for (Group group : user.getGroupList()) {
            groupNames.add(group.getGroupName());
        }
        return groupNames;
    }
}
