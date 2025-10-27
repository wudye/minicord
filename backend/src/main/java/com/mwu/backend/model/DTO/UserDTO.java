package com.mwu.backend.model.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class UserDTO {
    private String userId;
    private String userName;
    private String userAccount;
    private String avatarUrl;
    private String email;
    private String userRole;

}
