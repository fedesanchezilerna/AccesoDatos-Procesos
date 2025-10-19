package com.ilerna.accesodatos.RepasoExamen.Ejercicio00_Calculadora;

import java.util.Scanner;

/**
 * Crea una clase llamada Calculadora que permita al usuario realizar operaciones básicas
 * Parte1:
 * • Divida el primer número entre el segundo.
 * • Muestre el resultado en consola.
 * • Captura ArithmeticException.
 *
 * Parte 2
 * • Crea una excepción propia que lances cuando alguno de los parámetros de entrada no es numérico.
 */

public class Calculadora {
    
    /**
     Excepción personalizada para parámetros no numéricos
     */
    public static class ParametroNoNumericoException extends Exception {
        public ParametroNoNumericoException(String mensaje) {
            super(mensaje);
        }
    }
    
    /**
     * Valida si una cadena es un número válido
     */
    private static boolean esNumerico(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Realiza la división de dos números
     */
    public static double dividir(String num1Str, String num2Str) throws ParametroNoNumericoException, ArithmeticException {
        // Validar que ambos parámetros sean numéricos
        if (!esNumerico(num1Str)) {
            throw new ParametroNoNumericoException("El primer parámetro '" + num1Str + "' no es numérico");
        }
        if (!esNumerico(num2Str)) {
            throw new ParametroNoNumericoException("El segundo parámetro '" + num2Str + "' no es numérico");
        }
        
        double num1 = Double.parseDouble(num1Str);
        double num2 = Double.parseDouble(num2Str);
        
        // Verificar división por cero
        if (num2 == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        
        return num1 / num2;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EJERCICIO 00: CALCULADORA DE DIVISIÓN ===");
        System.out.println("Ingrese dos números para realizar la división:");
        
        try {
            System.out.print("Primer número: ");
            String num1Str = scanner.nextLine();
            
            System.out.print("Segundo número: ");
            String num2Str = scanner.nextLine();
            
            // Realizar la división
            double resultado = dividir(num1Str, num2Str);
            
            System.out.println("Resultado: " + resultado);
            
        } catch (ParametroNoNumericoException e) {
            System.err.println("Error de parámetro: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.err.println("Error aritmético: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
