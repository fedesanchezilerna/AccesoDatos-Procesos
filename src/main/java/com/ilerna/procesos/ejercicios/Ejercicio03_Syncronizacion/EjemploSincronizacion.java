
package com.ilerna.procesos.ejercicios.Ejercicio03_Syncronizacion;

import java.io.FileWriter;
import java.io.IOException;

public class EjemploSincronizacion {

    public static void main(String[] args) throws IOException {

        final FileWriter writer = new FileWriter("salida.txt", false); // sobreescribe cada vez

        // Runnable que escribe en el fichero compartido
        Runnable tarea = () -> {
            for (int i = 0; i < 100; i++) {
                String linea = Thread.currentThread().getName() +
                               " >>>>>>>>>>>>>> línea " + i + " <<<<<<<<<<<<<<";
                try {
                    // Simula trabajo y cambio de contexto
                    Thread.sleep((int) (Math.random() * 5));

                    // Mostrar en consola
                    System.out.println(linea);
                    
                    // Escritura sin sincronización al archivo
                    writer.write(linea + "\n");
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        // Crear cinco hilos con el mismo recurso compartido
        Thread hilo1 = new Thread(tarea, "Hilo-1");
        Thread hilo2 = new Thread(tarea, "Hilo-2");
        Thread hilo3 = new Thread(tarea, "Hilo-3");
        Thread hilo4 = new Thread(tarea, "Hilo-4");
        Thread hilo5 = new Thread(tarea, "Hilo-5");

        // Iniciar hilos
        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();

        // Esperar a que terminen
        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
            hilo4.join();
            hilo5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Cerrar el writer al final, cuando los hilos han terminado
        writer.close();
    }
}
