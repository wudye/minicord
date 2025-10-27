package com.mwu.backend.security;

import com.mwu.backend.model.entity.User;
import com.mwu.backend.repository.UserRepository;
import com.mwu.backend.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@Component
public class Oauth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    @Lazy
    private UserService  userService;
    @Autowired JwtUtils jwtUtils;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        OAuth2User oAuth2User =(OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        User userOptional = userService.findByEmail(email);
        if (userOptional == null) {
            User user = new User();
            user.setUserName(name);
            user.setEmail(email);
            user.setUserAccount(name);
            user.setAvatarUrl(oAuth2User.getAttribute("avatar_url"));
            user.setPassword(passwordEncoder.encode(generateRndomPassword()));
            userService.save(user);
        }
        String accessToken = jwtUtils.generateToken(name, "user");
        String refreshToken = jwtUtils.generateRefreshToken(name, "user");


        request.getSession().setAttribute("accessToken", accessToken);
        request.getSession().setAttribute("refreshToken", refreshToken);
        request.getSession().setAttribute("account", name);

        //response.sendRedirect("http://localhost:5173/login/success?accessToken=" + accessToken + "&refreshToken=" + refreshToken);

        response.sendRedirect("http://localhost:5173/login/success");

    }

    private String generateRndomPassword() {
        return UUID.randomUUID().toString().replace("-","").substring(0,12);
    }
}
