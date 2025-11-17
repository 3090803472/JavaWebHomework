package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    User findById(@Param("id") Long id);
    User findByUsername(@Param("username") String username);
    List<User> findAll();
    void insert(User user);
    void update(User user);
    void delete(@Param("id") Long id);
}

