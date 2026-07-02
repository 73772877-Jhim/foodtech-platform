package com.foodtech.platform.core.actors.ports.outbound;

import com.foodtech.platform.core.actors.domain.models.User;
import java.util.List;

public interface UserRepositoryPort {
    User findByUsername(String username);
    List<User> findAll();
    void save(User user);
    void deleteById(String id);
}