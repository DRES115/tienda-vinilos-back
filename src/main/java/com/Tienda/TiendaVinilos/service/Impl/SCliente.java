package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.Exception.ClienteNoEncontradoException;
import com.Tienda.TiendaVinilos.Exception.PasswordIncorrectaException;
import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.repository.ICliente;
import com.Tienda.TiendaVinilos.service.ClienteServiceImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SCliente implements ClienteServiceImpl {

    private final ICliente clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public SCliente(ICliente clienteRepository, PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ======================
    // 🔹 CONSULTAS GENERALES
    // ======================
    @Override
    public List<Cliente> consultarClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente consultarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID " + id));
    }

    @Override
    public List<ClienteAdminDTO> listarClientesAdmin() {
        return clienteRepository.findAll()
                .stream()
                .map(c -> new ClienteAdminDTO(
                        c.getClienteId(),
                        c.getEmail(),
                        c.getRole(),
                        c.getPassword(),
                        c.getStatus()
                ))
                .toList();
    }

    @Override
    public ClienteAdminDTO consultarClienteAdmin(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return new ClienteAdminDTO(
                cliente.getClienteId(),
                cliente.getEmail(),
                cliente.getRole(),
                cliente.getPassword() // hash BCrypt
        );
    }

    @Override
    public Cliente actualizarCliente(Long id, Cliente cliente) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID " + id));

        clienteExistente.setNombre(cliente.getNombre());
        clienteExistente.setEmail(cliente.getEmail());
        clienteExistente.setTelefono(cliente.getTelefono());
        clienteExistente.setDireccion(cliente.getDireccion());

        return clienteRepository.save(clienteExistente);
    }

    @Override
    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con ID " + id);
        }
        clienteRepository.deleteById(id);
    }

    // ======================
    // 🔹 REGISTRO
    // ======================
    @Override
    public Cliente adicionarCliente(Cliente cliente) {
        // Validar si el correo ya existe
        if (clienteRepository.findByEmail(cliente.getEmail()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        // Forzar rol CLIENTE
        cliente.setRole(Cliente.ROLE_CLIENTE);

        // Hashear contraseña
        cliente.setPassword(passwordEncoder.encode(cliente.getPassword()));

        return clienteRepository.save(cliente);
    }

    // ======================
    // 🔹 LOGIN
    // ======================
    @Override
    public Cliente autenticarCliente(String email, String password) {
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(ClienteNoEncontradoException::new);

        if (!passwordEncoder.matches(password, cliente.getPassword())) {
            throw new PasswordIncorrectaException("Contraseña incorrecta");
        }

        if (!"ACTIVO".equalsIgnoreCase(cliente.getStatus())) {
            throw new RuntimeException("Usuario inactivo");
        }

        return cliente;
    }

    // ======================
    // 🔹 ROLES Y STATUS
    // ======================
    @Override
    public Cliente actualizarRole(Long id, String nuevoRole) {
        if (!nuevoRole.equals(Cliente.ROLE_CLIENTE) && !nuevoRole.equals(Cliente.ROLE_ADMIN)) {
            throw new IllegalArgumentException("Rol no válido");
        }

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID " + id));

        cliente.setRole(nuevoRole);
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizarStatus(Long id, String status) {
        if (!status.equalsIgnoreCase("ACTIVO") && !status.equalsIgnoreCase("INACTIVO")) {
            throw new IllegalArgumentException("Status no válido");
        }

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID " + id));

        cliente.setStatus(status.toUpperCase());
        return clienteRepository.save(cliente);
    }

    // ======================
    // 🔹 PERFIL POR EMAIL
    // ======================
    @Override
    public Cliente consultarClientePorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public Cliente actualizarClientePorEmail(String email, Cliente datos) {
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setNombre(datos.getNombre());
        cliente.setTelefono(datos.getTelefono());
        cliente.setDireccion(datos.getDireccion());

        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Cliente no encontrado con email: " + email)
                );
    }
}
