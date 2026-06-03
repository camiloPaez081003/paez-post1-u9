package com.paez.paezpost1u9.service;

import com.paez.paezpost1u9.model.Usuario;
import com.paez.paezpost1u9.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    // Inyección por constructor exigida por la rúbrica
    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Transactional
    public void registrar(Usuario usuario) {
        // 1. Validar si el correo ya existe
        if (repo.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        // 2. Hashear la contraseña antes de guardar
        usuario.setContrasenia(encoder.encode(usuario.getContrasenia()));

        // 3. Asignar rol por defecto
        usuario.setRol("ROLE_USER");

        // 4. Guardar en la base de datos
        repo.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return repo.findAll();
    }
}