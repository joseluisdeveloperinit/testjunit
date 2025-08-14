package com.junit.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class CalculadoraTest {
    Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
        System.out.println("Preparando prueba...");
    }

    @Test
    @DisplayName("Prueba suma de números positivos")
    void testSumarPositivos() {
        assertEquals(5, Calculadora.sumar(3, 3));
    }

    @Test
    @DisplayName("Prueba si un número es par")
    void testEsPar() {
        assertAll(
            () -> assertTrue(calculadora.esPar(4)),
            () -> assertFalse(calculadora.esPar(5))
        );
    }

    @AfterEach
    void tearDown() {
        System.out.println("Limpieza después de la prueba...");
    }
}