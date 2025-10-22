package com.mwu.backend.service;

import com.mwu.backend.model.requests.LoginRequest;
import com.mwu.backend.model.responses.LoginResponse;
import com.mwu.backend.model.responses.RegistUser;

import java.util.List;

public interface UserService {
    void registAndCreateUser(RegistUser user);

    LoginResponse login(LoginRequest request);

    List<String> getUserGroupName();
    public List<Long> getUserGroupNameInGroupIds();

    }
