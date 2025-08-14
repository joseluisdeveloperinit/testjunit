package com.junit.test;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ParametrizadosTest {
	@ParameterizedTest
	@ValueSource(ints = { 1, 3, 5, 7 })
	void esImpar(int numero) {
		assertTrue(numero % 2 != 0);
	}

}
