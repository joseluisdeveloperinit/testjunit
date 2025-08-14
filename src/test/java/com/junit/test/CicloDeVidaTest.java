package com.junit.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.*;

class CicloDeVidaTest {

    @BeforeAll
    static void setupGlobal() {
        System.out.println("Se ejecuta UNA vez antes de TODAS las pruebas");
    }

    @BeforeEach
    void setup() {
        System.out.println("Se ejecuta antes de CADA prueba");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Se ejecuta después de CADA prueba");
    }

    @Test
    void prueba1() {
        assertTrue(true);
    }
}