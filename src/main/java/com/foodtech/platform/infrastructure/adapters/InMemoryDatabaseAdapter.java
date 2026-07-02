package com.foodtech.platform.infrastructure.adapters;

import com.foodtech.platform.core.actors.domain.models.User;
import com.foodtech.platform.core.actors.ports.outbound.UserRepositoryPort;
import java.util.ArrayList;
import java.util.List;

public class InMemoryDatabaseAdapter implements UserRepositoryPort {

    public InMemoryDatabaseAdapter() {
        System.out.println("[Database Adapter] Base de datos en memoria inicializada.");
    }

    // 1. Buscar por nombre de usuario
    @Override
    public User findByUsername(String username) {
        System.out.println("[Database Adapter]  Buscando en BD al usuario: " + username);
        
        // Simulamos encontrar al usuario admin con estado "Activo" tal como lo valida tu login
        if ("admin".equalsIgnoreCase(username)) {
            return new User("USR-001", "admin", "1234", "ADMINISTRATOR", "Activo");
        }
        
        return null; 
    }

    // 2. Listar todos los usuarios
    @Override
    public List<User> findAll() {
        System.out.println("[Database Adapter] Listando todos los usuarios de la BD.");
        List<User> users = new ArrayList<>();
        users.add(new User("USR-001", "admin", "1234", "ADMINISTRATOR", "Activo"));
        return users;
    }

    // 3. Guardar un usuario
    @Override
    public void save(User user) {
        System.out.println("[Database Adapter] Guardando nuevo usuario en BD: " + user.getUsername());
    }

    // 4. Eliminar un usuario por su ID
    @Override
    public void deleteById(String id) {
        System.out.println("[Database Adapter] 🗑️ Eliminando de la BD al usuario con ID: " + id);
    }
}