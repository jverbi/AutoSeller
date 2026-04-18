package com.AutoSeller.Project.user.customer.domain.outPort;

public interface PasswordHasher {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
