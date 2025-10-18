package com.ilerna.procesos.ejercicios.Ejercicio03_Syncronizacion;

import java.io.FileWriter;
import java.io.IOException;

public class EjemploSincronizacionSecuencial {

    public static void main(String[] args) throws IOException {
        final FileWriter writer = new FileWriter("salida_secuencial.txt", false);

        Runnable tarea = () -> {
            for (int i = 0; i < 100; i++) {
                String linea = Thread.currentThread().getName() +
                               " >>>>>>>>>>>>>> línea " + i +
                               " <<<<<<<<<<<<<<";
                try {
                    Thread.sleep((int) (Math.random() * 5));
                    
                    // Mostrar en consola
                    System.out.println(linea);
                    
                    // Escritura al archivo
                    writer.write(linea + "\n");
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread hilo1 = new Thread(tarea, "Hilo-1");
        Thread hilo2 = new Thread(tarea, "Hilo-2");
        Thread hilo3 = new Thread(tarea, "Hilo-3");
        Thread hilo4 = new Thread(tarea, "Hilo-4");
        Thread hilo5 = new Thread(tarea, "Hilo-5");

        // Arranco cada hilo secuencialmente y espero que termine antes del siguiente
        hilo1.start();
        try {
            hilo1.join(); // espero a que hilo1 termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        hilo2.start();
        try {
            hilo2.join(); // espero a que hilo2 termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        hilo3.start();
        try {
            hilo3.join(); // espero a que hilo3 termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        hilo4.start();
        try {
            hilo4.join(); // espero a que hilo4 termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        hilo5.start();
        try {
            hilo5.join(); // espero a que hilo5 termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        writer.close();
    }
}
