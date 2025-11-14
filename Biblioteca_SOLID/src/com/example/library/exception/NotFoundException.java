
package com.example.library.exception;

/** Excepción para entidades no encontradas (no usada directamente en el demo pero lista). */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}

