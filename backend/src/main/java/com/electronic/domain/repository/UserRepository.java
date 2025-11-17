package com.electronic.domain.repository;

import com.electronic.domain.model.User;
import java.util.List;

/**
 * 用户仓储接口
 */
public interface UserRepository {
    User findById(Long id);
    User findByUsername(String username);
    List<User> findAll();
    void save(User user);
    void update(User user);
    void delete(Long id);
}

