package com.electronic.application.service;

import com.electronic.domain.model.User;
import com.electronic.domain.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    public void createUser(User user) {
        User existing = userRepository.findByUsername(user.getUsername());
        if (existing != null) {
            throw new IllegalArgumentException("用户名已存在");
        }
        userRepository.save(user);
    }

    @Transactional
    public void updateUser(User user) {
        userRepository.update(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.delete(id);
    }
}

