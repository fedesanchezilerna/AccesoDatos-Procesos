package com.ilerna.procesos.ejercicios.Ejercicio03_Syncronizacion;

public class EjemploContadorRaceCondition {

    public static void main(String[] args) throws InterruptedException {
        
        // Crear un contador compartido
        Contador contador = new Contador();
        int cantidadHilos = 300000;

        System.out.println("Iniciando " + cantidadHilos + " hilos");
        System.out.println("Resultado esperado: " + cantidadHilos * 1000);
        System.out.println();

        // Crear x hilos que ejecutarán 1000 incrementos cada uno
        Thread[] hilos = new Thread[cantidadHilos];
        
        for (int i = 0; i < cantidadHilos; i++) {

            final int numeroHilo = i + 1;
            
            hilos[i] = new Thread(() -> {
                String nombreHilo = "Hilo-" + numeroHilo;

                for (int j = 0; j < 1000; j++) {
                    contador.incrementar();
                }
                
                System.out.println(nombreHilo + " hilo terminado");
            }, "Hilo-" + numeroHilo);
        }

        // Iniciar todos los hilos
        System.out.println("Iniciando hilos...");
        for (Thread hilo : hilos) {
            hilo.start();
        }

        // Esperar a que todos los hilos terminen
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Valor final contador: " + contador.getCuenta());
        System.out.println("Valor esperado: " + cantidadHilos * 1000);
        System.out.println("Diferencia: " + (cantidadHilos * 1000 - contador.getCuenta()));
    }
}
