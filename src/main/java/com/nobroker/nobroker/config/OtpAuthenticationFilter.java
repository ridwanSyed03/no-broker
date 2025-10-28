package com.nobroker.nobroker.config;

import com.nobroker.nobroker.security.AppUserDetails;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.*;
import org.springframework.security.web.authentication.*;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class OtpAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Only act on the final OTP verification POST
        if (!"/login".equals(request.getServletPath()) ||
                !"POST".equals(request.getMethod()) ||
                request.getParameter("otpFromForm") == null) {

            filterChain.doFilter(request, response);
            return;
        }

        String phone = request.getParameter("phoneNumber");   // already stripped of +91
        String otp   = request.getParameter("otpFromForm");

        // OTP already validated in UserController → just create auth token
        AppUserDetails userDetails = new AppUserDetails(
                com.nobroker.nobroker.entity.User.builder()
                        .phone(phone)
                        .enabled(true)
                        .build());

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        SecurityContextHolder.getContext().setAuthentication(auth);

        filterChain.doFilter(request, response);
    }
}