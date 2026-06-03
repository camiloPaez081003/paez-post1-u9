# Laboratorio: Sistema de Autenticación y Seguridad (Spring Security + MySQL)
**Estudiante:** Camilo Páez  
**Asignatura:** Programación Web - Unidad 9  
**Institución:** Universidad Francisco de Paula Santander (UFPS)

Este proyecto implementa un sistema robusto de autenticación, registro y control de acceso utilizando **Spring Boot 3**, **Spring Security**, **Thymeleaf**, **Spring Data JPA** y **MySQL**. Incluye validaciones del lado del servidor, encriptación de contraseñas con BCrypt y separación de roles (`ROLE_USER` / `ROLE_ADMIN`).

---

## 🚀 Evidencias de Funcionamiento

A continuación se presentan las capturas de pantalla que demuestran el correcto funcionamiento de los requerimientos solicitados en la guía de laboratorio:

### 1. Validación del Formulario de Registro (Backend)
Cuando se intenta registrar un usuario con campos vacíos o datos inválidos, las anotaciones de validación de Spring (`@Valid`, `@NotBlank`, `@Size`) capturan los errores y los despliegan en la interfaz en tiempo real.

![Validación de Errores](screenshots/01_registro_validacion_errores.png)

---

### 2. Registro Exitoso de Usuario
Demostración de un registro exitoso. El sistema encripta la contraseña usando `BCryptPasswordEncoder` antes de guardarla en la base de datos MySQL y redirige al login mostrando un mensaje de confirmación exitoso.

![Registro Exitoso](screenshots/02_registro_usuario_exitoso.png)

---

### 3. Control de Acceso y Seguridad (Bloqueo de Credenciales)
Spring Security valida las credenciales introducidas. Si el correo electrónico no existe o la contraseña no coincide con el hash almacenado, se niega el acceso e informa de manera segura al usuario.

![Credenciales Incorrectas](screenshots/03_login_credenciales_incorrectas.png)

---

### 4. Sesión Activa y Dashboard Principal
Pantalla protegida a la que solo se puede ingresar tras una autenticación exitosa. Thymeleaf y las etiquetas de Spring Security (`sec:authentication`) extraen y muestran de forma dinámica los datos del usuario conectado.

![Dashboard de Usuario](screenshots/04_dashboard_usuario_autenticado.png)

---

### 5. Estructura Limpia del Proyecto (IDE)
Vista general del entorno de desarrollo IntelliJ IDEA que evidencia una arquitectura limpia dividida por capas según los estándares de la industria (`config`, `controller`, `model`, `repository`, `service`).

![Estructura del Proyecto](screenshots/05_estructura_proyecto_intellij.png)

---

## 🛠️ Tecnologías y Configuración Utilizadas
- **Java 17** y **Spring Boot 3.x**
- **Spring Security** para autenticación basada en formularios.
- **Spring Data JPA** con Hibernate como proveedor ORM.
- **MySQL** como motor de Base de Datos relacional.
- **Thymeleaf** para el renderizado dinámico de vistas HTML5.