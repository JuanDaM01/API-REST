package com.finca.inventariocafe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class VariedadCafeException extends RuntimeException {
    public VariedadCafeException(String mensaje) {
        super(mensaje);
    }
}
