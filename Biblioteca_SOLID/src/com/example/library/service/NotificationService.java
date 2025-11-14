
package com.example.library.service;

/** Abstracción para notificaciones. Permite cambiar implementación sin tocar lógica de negocio. */
public interface NotificationService {
    void notifyBorrow(String userEmail, String bookTitle, String dueDateText);
    void notifyReturn(String userEmail, String bookTitle, String returnDateText);
}

