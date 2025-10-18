package com.ilerna.procesos.ejercicios.Ejercicio03_Syncronizacion;

public class Contador {
    private int cuenta = 0;

    public synchronized void incrementar() {
        cuenta++;
    }

    public int getCuenta() {
        return cuenta;
    }
}
