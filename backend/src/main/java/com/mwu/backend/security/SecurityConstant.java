package com.mwu.backend.security;

import java.util.List;

public final class SecurityConstant {

    public static final String[] PUBLIC_URLS = {
            "/api/user/login",
            "api/user/register",
            "/test/**",
            "/v3/api-docs",
            "/v3/api-docs/**",
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/swagger-resources/**"


    };
    public static final String[] ADMIN_URLS = {

    };

}
