package com.junit.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class Calculadora {
    public static int sumar(int a, int b) {
        return a + b;
    }

    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    
    @ParameterizedTest
    @CsvSource({"2, 3, 5", "10, 20, 30"})
    void sumaValores(int a, int b, int resultado) {
        assertEquals(resultado, Calculadora.sumar(a, b));
    }

}
