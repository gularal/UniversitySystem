package com.backend.university.service;

import com.backend.university.entity.Role;
import com.backend.university.entity.User;
import com.backend.university.exceptions.UserAlreadyRegisteredExceptions;
import com.backend.university.repository.RoleRepository;
import com.backend.university.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final RoleRepository roleRepository;

    @Override
    public User register(String email, String password) {
        //önce bu email sistemde varmı bakılır

        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isPresent())
            throw new UserAlreadyRegisteredExceptions("Email already registered");
            String encodedPassword = passwordEncoder.encode(password);
            Optional<Role> userRole = roleRepository.findRoleByAuthority("USER");

            if (userRole.isEmpty()){
                Role role = new Role();
                role.setAuthority("USER");
                userRole = Optional.of(roleRepository.save(role));
            }
            User user = new User();
            user.setEmail(email);
            user.setPassword(encodedPassword);
            user.setRoles(Set.of(userRole.get()));
            return userRepository.save(user);

    }
    }

