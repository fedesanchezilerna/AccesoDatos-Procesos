package com.ilerna.procesos.ejercicios.Ejercicio01_Paralelo;

import java.io.*;

/**
 * Clase que lanza dos procesos en paralelo: uno abre Google Chrome y otro ejecuta la clase Calculadora
 * para sumar dos números. Además, establece comunicación con el proceso de la Calculadora.
 * @see Ejercicio00_Calculadora.Calculadora
 */
public class LanzarSumador {

    public void chromeLauncher(Integer n1, Integer n2) {
        String chromeRoute = "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe";

        // ProcessBuilder para Chrome
        ProcessBuilder chromePb = new ProcessBuilder(chromeRoute);

        // ProcessBuilder para Calculadora
        ProcessBuilder calculadoraPb = new ProcessBuilder(
                "java",
                "-cp",
                "target/classes",
                "Ejercicio00_Calculadora.Calculadora",
                n1.toString(),
                n2.toString()
        );

        try {
            // lanza chrome sin esperar
            chromePb.start();

            // lanza calculadora y captura su salida
            Process calculadoraProcess = calculadoraPb.start();

            System.out.println("Ejecutando en paralelo:");
            System.out.println("- Chrome abierto");
            System.out.println("- Calculadora sumando " + n1 + " + " + n2);

            // BufferedWriter - enviar datos al proceso hijo
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(calculadoraProcess.getOutputStream()));
            // BufferedReader - recibir datos del proceso hijo
            BufferedReader reader = new BufferedReader(new InputStreamReader(calculadoraProcess.getInputStream()));

            // Enviar mensaje de comunicación al proceso hijo
            String mensajeInicial = "Hola Calculadora - Comunicación establecida desde LanzarSumador";
            writer.write(mensajeInicial);
            writer.newLine();
            writer.flush();

            System.out.println("[LANZARSUMADOR] Mensaje enviado a Calculadora: " + mensajeInicial);

            // Leer todas las respuestas del proceso hijo
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println("[LANZARSUMADOR] Respuesta recibida: " + linea);
            }

            writer.close();
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Fin ejecucion");
    }

    public static void main(String[] args) {
        LanzarSumador lanzarSumador = new LanzarSumador();

        lanzarSumador.chromeLauncher(1, 51);
        lanzarSumador.chromeLauncher(51, 100);

        System.out.println("Ambas ejecuciones finalizadas");
    }
}
