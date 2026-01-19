package com.Tienda.TiendaVinilos.Exception;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException() {
        super("El usuario no existe");
    }

    public ClienteNoEncontradoException(String message) {
        super(message);
    }
}