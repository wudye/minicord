package com.mwu.backend.service;

import com.mwu.backend.model.responses.RegistUser;

public interface UserService {
    void registAndCreateUser(RegistUser user);
}
