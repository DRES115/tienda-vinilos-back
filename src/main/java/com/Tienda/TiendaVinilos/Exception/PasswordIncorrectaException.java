package com.Tienda.TiendaVinilos.Exception;

public class PasswordIncorrectaException extends RuntimeException {

    public PasswordIncorrectaException(String contraseñaIncorrecta) {
        super("La contraseña es incorrecta");
    }
}