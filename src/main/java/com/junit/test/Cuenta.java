package com.junit.test;

public class Cuenta {
    private double saldo;
    private String numeroCuenta;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
        this.numeroCuenta = generarNumeroCuenta();
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto debe ser positivo");
        }
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto debe ser positivo");
        }
        if (saldo < monto) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        saldo -= monto;
    }

    private String generarNumeroCuenta() {
        return "C-" + (int) (Math.random() * 10000);
    }

    @Override
    public String toString() {
        return "Cuenta [" + numeroCuenta + "] Saldo: $" + saldo;
    }
}