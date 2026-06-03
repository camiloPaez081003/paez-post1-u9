package com.paez.paezpost1u9.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "El correo es obligatorio")
    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(nullable = false)
    private String contrasenia;

    @Column(nullable = false, length = 20)
    private String rol;

    private boolean activo = true;

    public Usuario() {}

    // Genera los Getters y Setters para todos los campos usando IntelliJ (Alt+Insert)
}