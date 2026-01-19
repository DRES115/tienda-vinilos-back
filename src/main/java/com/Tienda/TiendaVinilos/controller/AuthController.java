package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.AuthResponseDTO;
import com.Tienda.TiendaVinilos.dto.LoginDTO;
import com.Tienda.TiendaVinilos.dto.RegisterDTO;
import com.Tienda.TiendaVinilos.Exception.ClienteNoEncontradoException;
import com.Tienda.TiendaVinilos.Exception.PasswordIncorrectaException;
import com.Tienda.TiendaVinilos.service.Impl.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO request) {
        try {
            AuthResponseDTO response = authService.login(request);
            return ResponseEntity.ok(response);

        } catch (ClienteNoEncontradoException | PasswordIncorrectaException ex) {
            // ❌ Credenciales incorrectas
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ex.getMessage());

        } catch (Exception ex) {
            // ❌ Error inesperado (no filtrar detalles internos)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Credenciales inválidas");
        }
    }

    // 📝 REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterDTO request) {
        try {
            authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ex.getMessage());

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al registrar usuario");
        }
    }

    // 🚪 LOGOUT (JWT stateless → solo informativo)
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logout exitoso");
    }
}
