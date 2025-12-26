package com.Tienda.TiendaVinilos.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.DriverManager;

@RestController
@RequestMapping("/health")
public class PruebaConexion {

    @GetMapping("/prueba-conexion")
    public String probarConexion() {
        try (Connection conexion = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/xepdb1",
                "ADMIN",
                "123"
        )) {
            return "Conexión exitosa a Oracle ";
        } catch (Exception ex) {
            return "Error en la conexión: " + ex.getMessage();
        }
    }
}


