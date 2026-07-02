package com.foodtech.platform.core.actors.ports.inbound;

import com.foodtech.platform.core.actors.domain.models.User;
import java.util.List;

public interface LoginUseCase {
    User login(String username, String password);
    List<User> listAllUsers();
    void registerUser(User user);
    void removeUser(String id);
}