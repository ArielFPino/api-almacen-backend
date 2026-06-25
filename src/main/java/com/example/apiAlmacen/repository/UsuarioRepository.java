package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Aquí puedes agregar métodos personalizados, por ejemplo:
    Usuario findByEmail(String email);
}