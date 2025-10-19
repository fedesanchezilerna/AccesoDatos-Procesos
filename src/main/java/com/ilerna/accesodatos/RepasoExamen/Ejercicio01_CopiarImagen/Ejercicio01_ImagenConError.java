package com.ilerna.accesodatos.RepasoExamen.Ejercicio01_CopiarImagen;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * VERSIÓN CON ERROR INTENCIONADO PARA DEMOSTRAR FALLO EN PRUEBAS UNITARIAS
 * Esta versión modifica el contenido durante la copia para provocar errores
 */

public class Ejercicio01_ImagenConError {
    
    private static final int BUFFER_SIZE = 8192; // 8KB buffer
    
    /**
     * Copia un archivo byte a byte usando FileInputStream y FileOutputStream
     * VERSIÓN CON ERROR: Modifica el primer byte para demostrar fallo en pruebas
     */
    public static boolean copiarImagen(String rutaOrigen, String rutaDestino) {
        File archivoOrigen = new File(rutaOrigen);
        File archivoDestino = new File(rutaDestino);
        
        // Verificar que el archivo origen existe
        if (!archivoOrigen.exists()) {
            System.err.println("Error: El archivo origen no existe: " + rutaOrigen);
            return false;
        }
        
        // Crear directorio destino si no existe
        File directorioDestino = archivoDestino.getParentFile();
        if (directorioDestino != null && !directorioDestino.exists()) {
            directorioDestino.mkdirs();
        }
        
        try (FileInputStream fis = new FileInputStream(archivoOrigen);
             FileOutputStream fos = new FileOutputStream(archivoDestino)) {
            
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesLeidos;
            boolean primerBloque = true;
            
            System.out.println("Copiando archivo: " + archivoOrigen.getName());
            
            while ((bytesLeidos = fis.read(buffer)) != -1) {
                // ERROR INTENCIONADO: Modificar el primer byte del primer bloque
                if (primerBloque && bytesLeidos > 0) {
                    buffer[0] = (byte) (buffer[0] ^ 0xFF); // Invertir el primer byte
                    primerBloque = false;
                    System.out.println("⚠️  ERROR INTENCIONADO: Modificando primer byte para demostrar fallo en pruebas");
                }
                
                fos.write(buffer, 0, bytesLeidos);
            }
            
            fos.flush();
            System.out.println("Archivo copiado exitosamente a: " + rutaDestino);
            return true;
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: Archivo no encontrado - " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.err.println("Error de E/S durante la copia - " + e.getMessage());
            return false;
        } catch (SecurityException e) {
            System.err.println("Error: Sin permisos para acceder al archivo - " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.err.println("Error inesperado durante la copia - " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Verifica que dos archivos sean idénticos comparando sus tamaños y contenido
     */
    public static boolean verificarCopia(String rutaOrigen, String rutaDestino) {
        try {
            Path origen = Paths.get(rutaOrigen);
            Path destino = Paths.get(rutaDestino);
            
            // Verificar que ambos archivos existen
            if (!Files.exists(origen) || !Files.exists(destino)) {
                return false;
            }
            
            // Comparar tamaños
            if (Files.size(origen) != Files.size(destino)) {
                return false;
            }
            
            // Comparar contenido byte a byte
            return Files.mismatch(origen, destino) == -1;
            
        } catch (IOException e) {
            System.err.println("Error verificando la copia: " + e.getMessage());
            return false;
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== COPIADOR DE IMÁGENES CON ERROR INTENCIONADO ===");
        System.out.println("Esta versión modifica el contenido para demostrar fallos en pruebas unitarias");
        System.out.println("Ingrese la ruta del archivo de imagen a copiar:");
        System.out.print("Ruta: ");
        
        String rutaOrigen = scanner.nextLine().trim();
        
        if (rutaOrigen.isEmpty()) {
            // Usar imagen por defecto si no se especifica ruta
            rutaOrigen = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio01_CopiarImagen/origen/Vito_logo.jpg";
            System.out.println("Usando imagen por defecto: " + rutaOrigen);
        }
        
        String rutaDestino = rutaOrigen.replace(".jpg", "_copia_con_error.jpg");
        
        System.out.println("Archivo origen: " + rutaOrigen);
        System.out.println("Archivo destino: " + rutaDestino);
        
        // Realizar la copia con error
        boolean exito = copiarImagen(rutaOrigen, rutaDestino);
        
        if (exito) {
            // Verificar que la copia sea correcta (debería fallar)
            boolean verificacion = verificarCopia(rutaOrigen, rutaDestino);
            
            if (verificacion) {
                System.out.println("✓ Verificación exitosa: Los archivos son idénticos");
            } else {
                System.err.println("✗ Error en la verificación: Los archivos no son idénticos (ESPERADO)");
            }
        }
        
        scanner.close();
    }
}

