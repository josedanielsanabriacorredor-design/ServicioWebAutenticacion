package com.mimundolibro.servicioautenticacion.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mimundolibro.servicioautenticacion.model.Usuario;

/**
 * Gestiona las operaciones de acceso a los usuarios.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Busca un usuario por su nombre de usuario.
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);

    // Comprueba si el nombre de usuario ya está registrado.
    boolean existsByNombreUsuario(String nombreUsuario);
}
