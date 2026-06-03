package com.paez.paezpost1u9.repository;

import com.paez.paezpost1u9.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método para buscar a un usuario por su correo electrónico (útil para el login)
    Optional<Usuario> findByEmail(String email);

    // Método para verificar si un correo electrónico ya está registrado (útil para el registro)
    boolean existsByEmail(String email);
}