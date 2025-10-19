package com.ilerna.accesodatos.RepasoExamen.Ejercicio01_CopiarImagen;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * Copiar una imagen byte a byte usando streams
 *
 * Crear un programa que copie una imagen (src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio01_Imagen/origen/Vito_logo.jpg)
 * de una ubicación a otra (src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio01_Imagen/imagenDestino/destino)
 * usando únicamente clases básicas de streams (FileInputStream y FileOutputStream).
 * Descripción:
 * • El programa pedirá al usuario la ruta de un fichero de imagen (por ejemplo, .png, .jpg, .bmp).
 * • Abrirá ese fichero con un FileInputStream.
 * • Creará un fichero de salida con un nombre distinto (por ejemplo, añadiendo _copia al nombre).
 * • Copiará los bytes leídos del fichero original al fichero nuevo usando un buffer de bytes y FileOutputStream.
 * • Cerrará correctamente los streams.
 * • Captura las excepciones correctamente
 * • Al terminar, la imagen copia debe ser idéntica y abrirse sin problemas.
 * • Haz una prueba unitaria que verifique que se ha copiado bien
 * • En la prueba unitaria, asegúrate que la re-ejecución del test no da error
 * • Modifica la clase que copia ficheros para provocar que de error en la prueba unitaria.
 */

public class Ejercicio01_Imagen {
    
    private static final int BUFFER_SIZE = 8192; // 8KB buffer
    
    /**
     * Copia un archivo byte a byte usando FileInputStream y FileOutputStream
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
            
            System.out.println("Copiando archivo: " + archivoOrigen.getName());
            
            while ((bytesLeidos = fis.read(buffer)) != -1) {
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
     * Genera la ruta de destino añadiendo "_copia" al nombre del archivo
     */
    private static String generarRutaDestino(String rutaOrigen) {
        File archivoOrigen = new File(rutaOrigen);
        String nombreArchivo = archivoOrigen.getName();
        String directorioPadre = archivoOrigen.getParent();
        
        // Separar nombre y extensión
        int puntoIndex = nombreArchivo.lastIndexOf('.');
        String nombreSinExtension;
        String extension;
        
        if (puntoIndex > 0) {
            nombreSinExtension = nombreArchivo.substring(0, puntoIndex);
            extension = nombreArchivo.substring(puntoIndex);
        } else {
            nombreSinExtension = nombreArchivo;
            extension = "";
        }
        
        String nombreDestino = nombreSinExtension + "_copia" + extension;
        
        if (directorioPadre != null) {
            return directorioPadre + File.separator + nombreDestino;
        } else {
            return nombreDestino;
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
        
        System.out.println("=== EJERCICIO 01: COPIADOR DE IMÁGENES ===");
        System.out.println("Ingrese la ruta del archivo de imagen a copiar:");
        System.out.print("Ruta: ");
        
        String rutaOrigen = scanner.nextLine().trim();
        
        if (rutaOrigen.isEmpty()) {
            // Usar imagen por defecto si no se especifica ruta
            rutaOrigen = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio01_CopiarImagen/origen/Vito_logo.jpg";
            System.out.println("Usando imagen por defecto: " + rutaOrigen);
        }
        
        String rutaDestino = generarRutaDestino(rutaOrigen);
        
        System.out.println("Archivo origen: " + rutaOrigen);
        System.out.println("Archivo destino: " + rutaDestino);
        
        // Realizar la copia
        boolean exito = copiarImagen(rutaOrigen, rutaDestino);
        
        if (exito) {
            // Verificar que la copia sea correcta
            boolean verificacion = verificarCopia(rutaOrigen, rutaDestino);
            
            if (verificacion) {
                System.out.println("✓ Verificación exitosa: Los archivos son idénticos");
            } else {
                System.err.println("✗ Error en la verificación: Los archivos no son idénticos");
            }
        }
        
        scanner.close();
    }
}
