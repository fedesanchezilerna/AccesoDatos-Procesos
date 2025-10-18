package com.ilerna.accesodatos.ejercicios.Ejercicio04_StreamMethodComparison;

import java.io.*;
import java.util.Vector;

/**
 * DIFERENCIAS ENTRE FileInputStream Y SequenceInputStream
 * 
 * FileInputStream:
 * - Lee datos de UN SOLO archivo específico
 * - Acceso directo y eficiente a un archivo individual
 * - Permite operaciones como skip(), available(), mark(), reset()
 * - Ideal para leer archivos completos o partes específicas de un archivo
 * - Más eficiente en memoria y velocidad para archivos únicos
 * - Permite navegación aleatoria dentro del archivo (con RandomAccessFile)
 * 
 * SequenceInputStream:
 * - Concatena y lee MÚLTIPLES streams como si fuera uno solo
 * - Crea una vista unificada de varios archivos o streams
 * - Lee secuencialmente: cuando termina un stream, pasa automáticamente al siguiente
 * - NO soporta mark(), reset(), ni skip() - solo lectura secuencial
 * - Ideal para procesar múltiples archivos como una secuencia continua
 * - Útil para concatenar archivos, logs distribuidos, o streams fragmentados
 * - Mayor overhead debido a la gestión de múltiples streams
 */

public class FileInputStreamVSSquenceInputStream {
    
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACION FileInputStream vs SequenceInputStream ===\n");
        
        crearArchivosDeEjemplo();
        demostrarFileInputStream();
        demostrarSequenceInputStream();
        
        System.out.println("\n=== RESUMEN DE DIFERENCIAS ===");
        System.out.println("FileInputStream: UN archivo, operaciones avanzadas, máximo rendimiento");
        System.out.println("SequenceInputStream: MÚLTIPLES archivos, lectura secuencial, vista unificada");
    }
    
    /**
     * Crea archivos de ejemplo para las demostraciones
     */
    private static void crearArchivosDeEjemplo() {
        try {
            try (FileWriter fw = new FileWriter("archivo1.txt")) {
                fw.write("Contenido del archivo 1\nLínea 2 del archivo 1\n");
            }
            try (FileWriter fw = new FileWriter("archivo2.txt")) {
                fw.write("Contenido del archivo 2\nLínea 2 del archivo 2\n");
            }
            try (FileWriter fw = new FileWriter("archivo3.txt")) {
                fw.write("Contenido del archivo 3\nLínea 2 del archivo 3\n");
            }
            System.out.println("✓ Archivos creados\n");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Demuestra FileInputStream - Lee UN SOLO archivo
     */
    private static void demostrarFileInputStream() {
        System.out.println("1. FileInputStream - Lee UN archivo:");
        
        try (FileInputStream fis = new FileInputStream("archivo1.txt");
             BufferedReader br = new BufferedReader(new InputStreamReader(fis))) {
            
            System.out.println("   Contenido de archivo1.txt:");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("   " + linea);
            }
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        // Capacidades especiales
        try (FileInputStream fis = new FileInputStream("archivo1.txt")) {
            System.out.println("   Capacidades: available()=" + fis.available() + ", skip()=disponible");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Demuestra SequenceInputStream - Concatena MÚLTIPLES archivos
     */
    private static void demostrarSequenceInputStream() {
        System.out.println("\n2. SequenceInputStream - Concatena MÚLTIPLES archivos:");
        
        try {
            Vector<FileInputStream> streams = new Vector<>();
            streams.add(new FileInputStream("archivo1.txt"));
            streams.add(new FileInputStream("archivo2.txt"));
            streams.add(new FileInputStream("archivo3.txt"));
            
            try (SequenceInputStream sis = new SequenceInputStream(streams.elements());
                 BufferedReader br = new BufferedReader(new InputStreamReader(sis))) {
                
                System.out.println("   Contenido concatenado (los 3 archivos como uno):");
                String linea;
                while ((linea = br.readLine()) != null) {
                    System.out.println("   " + linea);
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        System.out.println("   Limitaciones: NO soporta mark(), reset(), skip() limitado");
    }
}
