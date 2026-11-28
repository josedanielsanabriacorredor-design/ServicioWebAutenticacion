package com.mimundolibro.servicioautenticacion.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mimundolibro.servicioautenticacion.service.AuthService;

/**
 * Recibe las solicitudes HTTP de registro e inicio de sesión.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Endpoint para registrar un usuario.
    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrar(
            @RequestBody Map<String, String> datos) {

        try {
            String mensaje = authService.registrar(
                    datos.get("nombreUsuario"),
                    datos.get("contrasena"));

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("mensaje", mensaje));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }

    // Endpoint para iniciar sesión.
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> iniciarSesion(
            @RequestBody Map<String, String> datos) {

        try {
            String mensaje = authService.iniciarSesion(
                    datos.get("nombreUsuario"),
                    datos.get("contrasena"));

            return ResponseEntity.ok()
                    .body(Map.of("mensaje", mensaje));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }
}
