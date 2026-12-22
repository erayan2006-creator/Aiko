package com.example.aiko.config;

import com.example.aiko.model.CarOwner;
import com.example.aiko.service.CarOwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
@EnableWebSecurity
@RequiredArgsConstructor
public class MainConfig {
    private final CarOwnerService carOwnerService;
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            CarOwner carOwner = carOwnerService.getCarOwnerByName(username);
            if (carOwner == null) throw new UsernameNotFoundException("User not found");
            else return carOwner;
        };
    }
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder ();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security) {
        var auth = security.getSharedObject(AuthenticationManagerBuilder.class);
        auth.userDetailsService(userDetailsService()).passwordEncoder(passwordEncoder());
        security.csrf(AbstractHttpConfigurer::disable);
        security.exceptionHandling(e -> e.accessDeniedPage("/forbidden"));
        security.formLogin(fl -> fl.loginProcessingUrl("/auth").usernameParameter("name").passwordParameter("password").loginPage("/sign-in").defaultSuccessUrl("/main", true).failureUrl("/sign-in?error"));
        security.logout(lg -> lg.logoutUrl("/log-out").logoutSuccessUrl("/sign-in"));
        return security.build();
    }
}