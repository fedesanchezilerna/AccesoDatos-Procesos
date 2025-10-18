package com.ilerna.accesodatos.ejercicios.Ejercicio02_GestionDeFicheros;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Ventas {
    public static void main(String[] args) {
        int totalVentas = 0;
        int totalCantidadProductos = 0;
        double sumaTotal = 0.0;
        double ventaMasCara = 0.0;
        String infoVentaMasCara = "";

        String rutaArchivo = "src\\main\\java\\Ejercicio02_GestionDeFicheros\\ventas.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;

                // Omitir líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                try {
                    // Dividir líneas con el separador ";"
                    String[] columnas = linea.split(";");

                    // Verificar que tenga exactamente 5 columnas
                    if (columnas.length != 5) {
                        System.err.println("Advertencia: Línea " + numeroLinea +
                                           " mal formateada (columnas esperados: 5, encontrados: "
                                           + columnas.length + "): " + linea);
                        continue;
                    }

                    // Extraer y convertir los datos
                    String id = columnas[0].trim();
                    // String fecha = columnas[1].trim(); // No se utiliza en los cálculos
                    String producto = columnas[2].trim();
                    int cantidad = Integer.parseInt(columnas[3].trim());
                    double precioUnitario = Double.parseDouble(columnas[4].trim());

                    // Calcular el valor total de esta venta
                    double valorVenta = cantidad * precioUnitario;

                    // Actualizar estadísticas
                    totalVentas++;
                    totalCantidadProductos += cantidad;
                    sumaTotal += valorVenta;

                    // Verificar si es la venta más cara
                    if (valorVenta > ventaMasCara) {
                        ventaMasCara = valorVenta;
                        infoVentaMasCara = String.format("ID %s - %s - %.2f €",
                                id, producto, valorVenta);
                    }

                } catch (NumberFormatException e) {
                    System.err.println("Error: Línea " + numeroLinea + ". Datos incorrectos: " + linea);
                    System.err.println(e.getMessage());
                } catch (Exception e) {
                    System.err.println("Error inesperado procesando línea " + numeroLinea + ": " + linea);
                    System.err.println(e.getMessage());
                }
            }

            // Imprimir resultados
            System.out.println("Total de ventas: " + totalVentas);
            System.out.println("Cantidad total de productos vendidos: " + totalCantidadProductos);
            System.out.printf("Importe total vendido: %.2f €%n", sumaTotal);
            if (!infoVentaMasCara.isEmpty()) {
                System.out.println("Venta más cara: " + infoVentaMasCara);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: Archivo no fue encontrado: " + e.getMessage());
        } catch (SecurityException e) {
            System.err.println("Error: No tienes permisos para acceder al archivo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}