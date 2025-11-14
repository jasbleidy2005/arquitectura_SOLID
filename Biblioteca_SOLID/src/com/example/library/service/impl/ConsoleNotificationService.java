
package com.example.library.service.impl;

import com.example.library.service.NotificationService;

/**
 * Implementación simple que imprime notificaciones en consola.
 */
public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notifyBorrow(String userEmail, String bookTitle, String dueDateText) {
        System.out.printf("NOTIFY BORROW -> to=%s: Has prestado '%s'. Devuelve antes de %s.%n", userEmail, bookTitle, dueDateText);
    }

    @Override
    public void notifyReturn(String userEmail, String bookTitle, String returnDateText) {
        System.out.printf("NOTIFY RETURN -> to=%s: Has devuelto '%s' en %s. Gracias.%n", userEmail, bookTitle, returnDateText);
    }
}

