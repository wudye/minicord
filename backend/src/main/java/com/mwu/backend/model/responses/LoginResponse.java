package com.mwu.backend.model.responses;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String accessToken;
    private String refreshToken;

    private String userId;
    private String userName;
    private String userAccount;
    private String avatarUrl;
    private String email;
    private String userRole;

}
