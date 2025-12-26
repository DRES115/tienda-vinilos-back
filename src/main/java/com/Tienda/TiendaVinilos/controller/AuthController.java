package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.AuthResponseDTO;
import com.Tienda.TiendaVinilos.dto.LoginDTO;
import com.Tienda.TiendaVinilos.dto.RegisterDTO;
import com.Tienda.TiendaVinilos.service.Impl.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "**")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @RequestBody LoginDTO request
    ) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }




    @PostMapping("/register")
    public String register(@RequestBody RegisterDTO request) {

        authService.register(request);

        return "Usuario registrado correctamente";
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logout exitoso");
    }

}

