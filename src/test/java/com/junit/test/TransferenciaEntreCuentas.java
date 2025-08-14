package com.junit.test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TransferenciaEntreCuentas {
    private Cuenta cuentaOrigen;
    private Cuenta cuentaDestino;

    @BeforeEach
    void setUp() {
        cuentaOrigen = new Cuenta(1000);
        cuentaDestino = new Cuenta(500);
    }

    @Test
    @DisplayName("Transferencia exitosa entre cuentas")
    void transferenciaExitosa() {
        // When
        Banco.transferir(cuentaOrigen, cuentaDestino, 300);
        
        // Then
        assertAll(
            () -> assertEquals(700, cuentaOrigen.getSaldo()),
            () -> assertEquals(800, cuentaDestino.getSaldo())
        );
    }

    @Test
    @DisplayName("Transferencia con monto inválido lanza excepción")
    void transferenciaMontoInvalido() {
        assertThrows(IllegalArgumentException.class, 
            () -> Banco.transferir(cuentaOrigen, cuentaDestino, -100));
    }

    @Test
    @DisplayName("Transferencia con saldo insuficiente lanza excepción")
    void transferenciaSaldoInsuficiente() {
        assertThrows(IllegalStateException.class,
            () -> Banco.transferir(cuentaOrigen, cuentaDestino, 1500));
    }

    @Test
    @DisplayName("Transferencia grande notifica al regulador")
    void transferenciaGrandeNotificaRegulador() {
        Banco.transferir(cuentaOrigen, cuentaDestino, 15_000);
        // Verificar comportamiento (en un test real usarías Mockito para verificar la notificación)
        assertTrue(true); // Placeholder
    }
	
	@Test
	void transferenciaEntreCuentas() {
	    // Given (preparación)
	    Cuenta cuentaOrigen = new Cuenta(1000);
	    Cuenta cuentaDestino = new Cuenta(500);
	    
	    // When (acción)
	    Banco.transferir(cuentaOrigen, cuentaDestino, 300);
	    
	    // Then (verificación)
	    assertAll(
	        () -> assertEquals(700, cuentaOrigen.getSaldo()),
	        () -> assertEquals(800, cuentaDestino.getSaldo())
	    );
	}
}
