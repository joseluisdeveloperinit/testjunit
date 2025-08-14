package com.junit.test;

public class Banco {
    public static void transferir(Cuenta origen, Cuenta destino, double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto de transferencia inválido");
        }
        
        origen.retirar(monto);
        destino.depositar(monto);
        
        // Simular procesamiento externo
        if (monto > 10_000) {
            notificarRegulador(origen, destino, monto);
        }
    }

    private static void notificarRegulador(Cuenta origen, Cuenta destino, double monto) {
        // Lógica de notificación a entidades regulatorias
        System.out.println("Notificando transferencia de $" + monto + 
                         " desde " + origen + " a " + destino);
    }
}