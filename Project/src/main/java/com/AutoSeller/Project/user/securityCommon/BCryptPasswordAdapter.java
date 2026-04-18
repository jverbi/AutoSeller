package com.AutoSeller.Project.user.securityCommon;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;

@Component
public class BCryptPasswordAdapter implements PasswordHasher {
    
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public BCryptPasswordAdapter() {
        this.bCryptPasswordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public String encode(String rawPassword) {
        return bCryptPasswordEncoder.encode(rawPassword);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return bCryptPasswordEncoder.matches(rawPassword, encodedPassword);
    }
}
