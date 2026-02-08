package com.example.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final String codigo;
    private final String mensaje;

    public BusinessException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
        this.mensaje = mensaje;
    }
}
