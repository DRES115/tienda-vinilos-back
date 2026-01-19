package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.Config.JwtUtil;
import com.Tienda.TiendaVinilos.dto.AuthResponseDTO;
import com.Tienda.TiendaVinilos.dto.LoginDTO;
import com.Tienda.TiendaVinilos.dto.RegisterDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.repository.ICliente;
import com.Tienda.TiendaVinilos.Exception.ClienteNoEncontradoException;
import com.Tienda.TiendaVinilos.Exception.PasswordIncorrectaException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ICliente clienteRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            ICliente clienteRepository,
            JwtUtil jwtUtil,
            PasswordEncoder passwordEncoder
    ) {
        this.clienteRepository = clienteRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // REGISTER
    // =========================
    public void register(RegisterDTO request) {

        // ✅ Verificar si el email ya existe
        if (clienteRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());
        cliente.setRole(Cliente.ROLE_CLIENTE); // usar constante
        cliente.setStatus("ACTIVO");

        // ✅ Hashear contraseña
        cliente.setPassword(passwordEncoder.encode(request.getPassword()));

        clienteRepository.save(cliente);
    }

    // =========================
    // LOGIN
    // =========================
    public AuthResponseDTO login(LoginDTO request) {

        Cliente cliente = clienteRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ClienteNoEncontradoException("Usuario no encontrado"));

        // ✅ Validar contraseña
        if (!passwordEncoder.matches(request.getPassword(), cliente.getPassword())) {
            throw new PasswordIncorrectaException("Contraseña incorrecta");
        }

        // ✅ Opcional: validar que el cliente esté activo
        if (!"ACTIVO".equalsIgnoreCase(cliente.getStatus())) {
            throw new RuntimeException("Usuario inactivo");
        }

        String role = cliente.getRole();

        // ✅ Generar token JWT
        String token = jwtUtil.generarToken(cliente.getEmail(), role);

        return new AuthResponseDTO(
                token,
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getEmail(),
                role
        );
    }
}
