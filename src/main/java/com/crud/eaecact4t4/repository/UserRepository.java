package com.crud.eaecact4t4.repository;

import com.crud.eaecact4t4.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA crea la consulta automáticamente basándose en el nombre del método
    User findByUsername(String username);
    
    // Método adicional por si necesitas verificar si un usuario ya existe al registrar
    boolean existsByUsername(String username);
}
