package com.mwu.backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final UserDetailsServiceImpl userDetailsService;
    @Override
    protected void doFilterInternal(
                                    @NotNull HttpServletRequest request,
                                    @NotNull  HttpServletResponse response,
                                    @NotNull FilterChain filterChain) throws ServletException, IOException {

        String path = request.getRequestURI();
        if (Arrays.asList(SecurityConstant.PUBLIC_URLS).contains(path)) {
            filterChain.doFilter(request, response);
            return;
        }
        if (Arrays.asList(SecurityConstant.ADMIN_URLS).contains(path)) {
            // TODO  Here you can add additional checks for admin access if needed
            filterChain.doFilter(request, response);
            return;
        }
        String authHeader = request.getHeader("Authorization");
        if(authHeader != null && authHeader.startsWith("Bearer ")) {
            String jwtToken = authHeader.substring(7);


            // is this jwtTOken valid

            if (jwtUtils.isValidateToken(jwtToken)) {
                String username = jwtUtils.getUserNameFromToken(jwtToken);

                UserDetails userDetails =  userDetailsService.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken authenticationToken
                        = new UsernamePasswordAuthenticationToken(username, null, userDetails.getAuthorities());
                authenticationToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }

            // put the user info into SecurityContextHolder

        }
        filterChain.doFilter(request, response);

    }
}
