package com.ilerna.procesos.ejercicios.Ejercicio03_Syncronizacion;

import java.io.FileWriter;
import java.io.IOException;

public class EjemploSincronizacionOrdenada {

    private static final Object lock = new Object();
    private static volatile int turnoActual = 1; // indica qué hilo puede escribir (1-5)

    public static void main(String[] args) throws IOException, InterruptedException {
        final FileWriter writer = new FileWriter("salida_ordenada.txt", false);

        Runnable tarea = () -> {
            String nombreHilo = Thread.currentThread().getName();
            int numeroHilo = Integer.parseInt(nombreHilo.split("-")[1]); // Extrae el número del hilo

            try {
                for (int i = 0; i < 100; i++) {
                    synchronized (lock) {
                        // Esperar hasta que sea el turno de este hilo
                        while (turnoActual != numeroHilo) {
                            lock.wait();
                        }

                        // Escribe la línea
                        String linea = nombreHilo + " >>>>>>>>>>>>>> línea " + i + " <<<<<<<<<<<<<<";
                        
                        // Mostrar en consola
                        System.out.println(linea);
                        
                        // Escritura al archivo
                        writer.write(linea + "\n");

                        // Avanza al siguiente turno (cíclico del 1 al 5)
                        turnoActual = (turnoActual % 5) + 1;

                        // Notifica a todos los hilos para que comprueben si es su turno
                        lock.notifyAll();
                    }

                    Thread.sleep((int) (Math.random() * 5));
                }
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread hilo1 = new Thread(tarea, "Hilo-1");
        Thread hilo2 = new Thread(tarea, "Hilo-2");
        Thread hilo3 = new Thread(tarea, "Hilo-3");
        Thread hilo4 = new Thread(tarea, "Hilo-4");
        Thread hilo5 = new Thread(tarea, "Hilo-5");

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();
        hilo4.join();
        hilo5.join();

        writer.close();
    }
}
