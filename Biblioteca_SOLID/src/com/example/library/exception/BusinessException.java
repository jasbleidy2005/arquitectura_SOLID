
package com.example.library.exception;

/** Excepción para reglas de negocio. */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) { super(message); }
}
