package com.mwu.backend.model.requests;

import lombok.Getter;

@Getter
public class UpdateUser {

    private String userName;
    private String avatarUrl;
    private String password;
}
