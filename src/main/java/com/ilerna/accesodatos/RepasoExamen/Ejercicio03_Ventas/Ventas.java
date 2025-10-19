package com.ilerna.accesodatos.RepasoExamen.Ejercicio03_Ventas;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Desarrollar un programa que lea el fichero ventas.txt
 * (src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio03_Ventas/ventas.txt)
 * y muestre por pantalla:
 * • El número total de ventas.
 * • La cantidad total de productos vendidos.
 * • La suma total en euros de todas las ventas.
 * • La venta más cara (mostrar ID, producto y total de esa venta).
 *
 * Requisitos
 * • Utilizar exclusivamente clases de la API java.io (por ejemplo: FileReader, BufferedReader, etc.).
 * • No utilizar librerías externas ni bases de datos.
 * • Controlar posibles excepciones relacionadas con el acceso a ficheros.
 * • Cada venta puede calcularse como CANTIDAD * PRECIO_UNITARIO.
 * • Usa Double.parseDouble() y Integer.parseInt() para convertir los valores.
 * • Usa String.split(";") para separar los campos de cada línea.
 * • Controla posibles errores como líneas mal formateadas o datos numéricos incorrectos
 * Total de ventas: 3
 * Cantidad total de productos vendidos: 4
 * Importe total vendido: 265.99 €
 * Venta más cara: ID 003 - Monitor - 199.99 €
 */

public class Ventas {
    
    private static final String RUTA_ARCHIVO = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio03_Ventas/ventas.txt";
    
    /**
     * Clase para almacenar información de una venta
     */
    public static class Venta {
        private String id;
        private String fecha;
        private String producto;
        private int cantidad;
        private double precioUnitario;
        private double total;
        
        public Venta(String id, String fecha, String producto, int cantidad, double precioUnitario) {
            this.id = id;
            this.fecha = fecha;
            this.producto = producto;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.total = cantidad * precioUnitario;
        }
        
        // Getters
        public String getId() { return id; }
        public String getFecha() { return fecha; }
        public String getProducto() { return producto; }
        public int getCantidad() { return cantidad; }
        public double getPrecioUnitario() { return precioUnitario; }
        public double getTotal() { return total; }
        
        @Override
        public String toString() {
            return String.format("ID %s - %s - %.2f €", id, producto, total);
        }
    }
    
    /**
     * Clase para almacenar estadísticas de ventas
     */
    public static class EstadisticasVentas {
        private int totalVentas = 0;
        private int totalCantidadProductos = 0;
        private double sumaTotal = 0.0;
        private Venta ventaMasCara = null;
        
        public void agregarVenta(Venta venta) {
            totalVentas++;
            totalCantidadProductos += venta.getCantidad();
            sumaTotal += venta.getTotal();
            
            if (ventaMasCara == null || venta.getTotal() > ventaMasCara.getTotal()) {
                ventaMasCara = venta;
            }
        }
        
        public void imprimirEstadisticas() {
            System.out.println("=== ESTADÍSTICAS DE VENTAS ===");
            System.out.println("Total de ventas: " + totalVentas);
            System.out.println("Cantidad total de productos vendidos: " + totalCantidadProductos);
            System.out.printf("Importe total vendido: %.2f €%n", sumaTotal);
            
            if (ventaMasCara != null) {
                System.out.println("Venta más cara: " + ventaMasCara);
            } else {
                System.out.println("No hay ventas registradas");
            }
        }
        
        // Getters para pruebas unitarias
        public int getTotalVentas() { return totalVentas; }
        public int getTotalCantidadProductos() { return totalCantidadProductos; }
        public double getSumaTotal() { return sumaTotal; }
        public Venta getVentaMasCara() { return ventaMasCara; }
    }
    
    /**
     * Parsea una línea del archivo de ventas
     * Formato esperado: ID;Fecha;Producto;Cantidad;PrecioUnitario
     */
    public static Venta parsearLineaVenta(String linea, int numeroLinea) throws IllegalArgumentException {
        if (linea == null || linea.trim().isEmpty()) {
            throw new IllegalArgumentException("Línea vacía en línea " + numeroLinea);
        }
        
        String[] campos = linea.split(";");
        
        if (campos.length != 5) {
            throw new IllegalArgumentException(
                String.format("Línea %d mal formateada: esperados 5 campos, encontrados %d", 
                            numeroLinea, campos.length));
        }
        
        try {
            String id = campos[0].trim();
            String fecha = campos[1].trim();
            String producto = campos[2].trim();
            int cantidad = Integer.parseInt(campos[3].trim());
            double precioUnitario = Double.parseDouble(campos[4].trim());
            
            // Validaciones básicas
            if (cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
            }
            if (precioUnitario < 0) {
                throw new IllegalArgumentException("El precio unitario no puede ser negativo");
            }
            
            return new Venta(id, fecha, producto, cantidad, precioUnitario);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                String.format("Error de formato numérico en línea %d: %s", numeroLinea, e.getMessage()));
        }
    }
    
    /**
     * Procesa el archivo de ventas y calcula estadísticas
     */
    public static EstadisticasVentas procesarVentas(String rutaArchivo) {
        EstadisticasVentas estadisticas = new EstadisticasVentas();
        int numeroLinea = 0;
        int ventasProcesadas = 0;
        int erroresEncontrados = 0;
        
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            
            System.out.println("Procesando archivo: " + rutaArchivo);
            
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                
                // Omitir líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    Venta venta = parsearLineaVenta(linea, numeroLinea);
                    estadisticas.agregarVenta(venta);
                    ventasProcesadas++;
                    
                    System.out.println("✓ Línea " + numeroLinea + ": " + venta);
                    
                } catch (IllegalArgumentException e) {
                    System.err.println("✗ Error en línea " + numeroLinea + ": " + e.getMessage());
                    System.err.println("  Contenido: " + linea);
                    erroresEncontrados++;
                }
            }
            
            System.out.println("\n=== RESUMEN DEL PROCESAMIENTO ===");
            System.out.println("Líneas procesadas: " + numeroLinea);
            System.out.println("Ventas válidas: " + ventasProcesadas);
            System.out.println("Errores encontrados: " + erroresEncontrados);
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: Archivo no encontrado: " + e.getMessage());
        } catch (SecurityException e) {
            System.err.println("Error: Sin permisos para acceder al archivo: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de E/S leyendo el archivo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
        
        return estadisticas;
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 03: PROCESADOR DE VENTAS ===\n");
        
        // Procesar el archivo de ventas
        EstadisticasVentas estadisticas = procesarVentas(RUTA_ARCHIVO);
        
        // Mostrar estadísticas finales
        System.out.println();
        estadisticas.imprimirEstadisticas();
    }
}
