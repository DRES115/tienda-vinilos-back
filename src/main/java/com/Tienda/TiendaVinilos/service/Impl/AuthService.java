package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.dto.AuthResponseDTO;
import com.Tienda.TiendaVinilos.dto.LoginDTO;
import com.Tienda.TiendaVinilos.dto.RegisterDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.repository.ICliente;
import com.Tienda.TiendaVinilos.Config.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ICliente clienteRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(ICliente clienteRepository,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // REGISTER (SIN CAMBIOS)
    // =========================
    public void register(RegisterDTO request) {

        if (clienteRepository.findByEmail(request.getEmail()) != null) {
            throw new RuntimeException("El email ya está registrado");
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());

        cliente.setRole("CLIENTE");
        cliente.setStatus("ACTIVO");

        cliente.setPassword(passwordEncoder.encode(request.getPassword()));

        clienteRepository.save(cliente);
    }

    // =========================
    // LOGIN (MEJORADO, NO ROTO)
    // =========================
    public AuthResponseDTO login(LoginDTO request) {

        Cliente cliente = clienteRepository.findByEmail(request.getEmail());

        if (cliente == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        if (!passwordEncoder.matches(request.getPassword(), cliente.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String role = cliente.getRole();

        if (role == null) {
            throw new RuntimeException("El usuario no tiene rol asignado");
        }

        role = role.toUpperCase().trim();

        if (!role.equals("CLIENTE") && !role.equals("ADMIN")) {
            throw new RuntimeException("Rol inválido: " + role);
        }

        // 🔑 JWT (MISMA LÓGICA DE SIEMPRE)
        String token = jwtUtil.generarToken(
                cliente.getEmail(),
                role
        );

        // 📦 RESPUESTA COMPLETA (NUEVO)
        return new AuthResponseDTO(
                token,
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getEmail(),
                role
        );
    }
}
