package com.example.test_day_2.service;

import com.example.test_day_2.model.User;
import com.example.test_day_2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailServiceImpl implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not found"));

        System.out.println("Loading user: " + user.getName() + " with role: " + user.getRole());

        // If role already has ROLE_ prefix, use it as is, otherwise add it
        String authority = user.getRole().startsWith("ROLE_") ? user.getRole() : "ROLE_" + user.getRole();
        System.out.println("Final authority: " + authority);

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getName())
                .password(user.getPassword())
                .authorities(Collections.singleton(new SimpleGrantedAuthority(authority)))
                .build();
    }
}
