package com.foodtech.platform.core.actors.application;

import com.foodtech.platform.core.actors.domain.models.User;
import com.foodtech.platform.core.actors.ports.inbound.LoginUseCase;
import com.foodtech.platform.core.actors.ports.outbound.UserRepositoryPort;
import java.util.List;

public class LoginUseCaseImpl implements LoginUseCase {
    
    private final UserRepositoryPort userRepositoryPort;

    public LoginUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User login(String username, String password) {
        User user = userRepositoryPort.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            if ("Activo".equals(user.getStatus())) {
                return user;
            }
            throw new RuntimeException("El usuario se encuentra Inactivo.");
        }
        throw new RuntimeException("Credenciales incorrectas.");
    }

    @Override
    public List<User> listAllUsers() {
        return userRepositoryPort.findAll();
    }

    @Override
    public void registerUser(User user) {
        userRepositoryPort.save(user);
    }

    @Override
    public void removeUser(String id) {
        userRepositoryPort.deleteById(id);
    }
}