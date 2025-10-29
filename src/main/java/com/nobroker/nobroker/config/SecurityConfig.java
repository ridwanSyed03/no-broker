package com.nobroker.nobroker.config;

import org.springframework.context.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    public SecurityConfig(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }



    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/","/property/rent","/property/sale","/property/pg",
                                "/property/flatmate","/property/plot","/property/commercial/rent",
                                "/property/commercial/buy","/search","/navigate","/signup-login",
                                "/signup","/login","/verifyOtp","/complete-signup",
                                "/commercial-details/**","/residential-rent-details/**","/residential-sale-details/**",
                                "/residential-pg-details/**","/residential-plot-details/").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.disable())
                .httpBasic(httpBasic -> httpBasic.disable())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                ).exceptionHandling(ex -> ex
                        // For 401 Unauthorized
                        .authenticationEntryPoint((request, response, authException) ->
                                response.sendRedirect("/signup-login"))
                        // For 403 Forbidden
                        .accessDeniedHandler((request, response, accessDeniedException) ->
                                response.sendRedirect("/signup-login"))
                );

        return http.build();
    }

}