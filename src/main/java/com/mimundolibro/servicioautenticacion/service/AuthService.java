package com.mimundolibro.servicioautenticacion.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mimundolibro.servicioautenticacion.model.Usuario;
import com.mimundolibro.servicioautenticacion.repository.UsuarioRepository;

/**
 * Contiene la lógica de registro e inicio de sesión.
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Registra un usuario nuevo.
    public String registrar(String nombreUsuario, String contrasena) {

        if (nombreUsuario == null || nombreUsuario.isBlank()
                || contrasena == null || contrasena.isBlank()) {
            throw new IllegalArgumentException(
                    "El usuario y la contraseña son obligatorios.");
        }

        if (usuarioRepository.existsByNombreUsuario(nombreUsuario)) {
            throw new IllegalArgumentException(
                    "El nombre de usuario ya está registrado.");
        }

        // La contraseña se guarda utilizando BCrypt.
        String contrasenaEncriptada =
                passwordEncoder.encode(contrasena);

        Usuario usuario = new Usuario(
                nombreUsuario, contrasenaEncriptada);

        usuarioRepository.save(usuario);

        return "Registro satisfactorio.";
    }

    // Comprueba las credenciales de inicio de sesión.
    public String iniciarSesion(
            String nombreUsuario, String contrasena) {

        Usuario usuario = usuarioRepository
                .findByNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Error en la autenticación."));

        if (!passwordEncoder.matches(
                contrasena, usuario.getContrasena())) {
            throw new IllegalArgumentException(
                    "Error en la autenticación.");
        }

        return "Autenticación satisfactoria.";
    }
}
