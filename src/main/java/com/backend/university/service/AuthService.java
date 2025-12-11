package com.backend.university.service;

import com.backend.university.entity.User;

public interface AuthService {
    User register(String email, String password);
}
