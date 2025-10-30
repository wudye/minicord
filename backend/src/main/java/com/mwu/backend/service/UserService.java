package com.mwu.backend.service;

import com.mwu.backend.model.DTO.UserDTO;
import com.mwu.backend.model.entity.User;
import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.requests.UpdateUser;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;

import java.util.List;

public interface UserService {
    void registAndCreateUser(RegistUser user);

    LoginResponse login(LoginRequest request);


    List<String> getUserGroupName();
    public List<Long> getUserGroupNameInGroupIds();

    User findByEmail(String email);

    UserDTO getCurrentUser();

    UserDTO findByUserName(String name);

    void save(User user);

    void update(UpdateUser userDTO);
}
