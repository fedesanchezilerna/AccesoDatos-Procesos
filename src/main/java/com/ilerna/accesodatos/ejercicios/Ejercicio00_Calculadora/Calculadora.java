package com.ilerna.accesodatos.ejercicios.Ejercicio00_Calculadora;

import java.io.*;

public class Calculadora {
    public static void main(String[] args) throws IOException {
        double num1 = Double.parseDouble(args[0]);
        double num2 = Double.parseDouble(args[1]);
        double resultado = num1 + num2;

        // BufferedReader - leer de stdin
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        // BufferedWriter - escribir a stdout
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // Enviar log inicial de comunicación
        writer.write("[CALCULADORA] Proceso iniciado - Esperando comunicación del proceso padre");
        writer.newLine();
        writer.flush();

        // Leer mensaje del proceso padre
        String mensajePadre = reader.readLine();
        if (mensajePadre != null) {
            writer.write("[CALCULADORA] Mensaje recibido del proceso padre: " + mensajePadre);
            writer.newLine();
            writer.flush();
        }

        // Realizar el cálculo y enviar resultado con log
        writer.write("[CALCULADORA] Realizando cálculo");
        writer.newLine();
        writer.write(num1 + " + " + num2 + " = " + resultado);
        writer.newLine();
        writer.write("[CALCULADORA] Calculo completado - Comunicación finalizada");
        writer.newLine();
        writer.flush();

        reader.close();
        writer.close();
    }
}