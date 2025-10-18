package com.ilerna.accesodatos.ejercicios.Ejercicio04_StreamMethodComparison;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DIFERENCIAS ENTRE FileOutputStream Y ObjectOutputStream
 * 
 * FileOutputStream:
 * - Escribe datos binarios RAW (bytes primitivos) directamente al archivo
 * - No preserva la estructura de los objetos Java
 * - Más eficiente en memoria y velocidad para datos simples
 * - Los datos escritos son legibles por cualquier aplicación que entienda el formato
 * - Ideal para escribir arrays de bytes, texto, o datos primitivos
 * - No maneja automáticamente la serialización de objetos
 * 
 * ObjectOutputStream:
 * - Escribe objetos Java serializados (implementan Serializable)
 * - Preserva la estructura completa del objeto, incluyendo tipos de datos
 * - Automáticamente maneja la serialización de objetos complejos
 * - Los datos solo pueden ser leídos por aplicaciones Java con ObjectInputStream
 * - Incluye metadatos sobre los objetos (nombres de clase, tipos, etc.)
 * - Ideal para persistir objetos Java completos con todas sus propiedades
 * - Mayor overhead de memoria debido a los metadatos
 */

public class FileOutputStreamVSObjectOutputStream {
    
    public static void main(String[] args) {
        String texto = "Hola Mundo desde Java!";
        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Juan", 25, "Ingeniero"));
        personas.add(new Persona("María", 30, "Doctora"));
        
        System.out.println("=== DEMOSTRACION FileOutputStream vs ObjectOutputStream ===\n");
        
        demostrarFileOutputStream(texto);
        demostrarObjectOutputStream(personas);
        compararTamanosArchivos();
        
        System.out.println("\n=== RESUMEN DE DIFERENCIAS ===");
        System.out.println("FileOutputStream: Rápido, eficiente, datos RAW, legible por cualquier aplicación");
        System.out.println("ObjectOutputStream: Automático, preserva objetos, solo Java, mayor overhead");
    }
    
    /**
     * Demuestra FileOutputStream - Escribe bytes RAW
     */
    private static void demostrarFileOutputStream(String texto) {
        System.out.println("1. FileOutputStream - Escribe bytes RAW:");
        
        try (FileOutputStream fos = new FileOutputStream("archivo_fileoutputstream.txt")) {
            fos.write(texto.getBytes("UTF-8"));
            fos.write("\nLínea adicional".getBytes("UTF-8"));
            
            System.out.println("   ✓ Datos escritos como bytes directamente\n");
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Demuestra ObjectOutputStream - Serializa objetos automáticamente
     */
    private static void demostrarObjectOutputStream(List<Persona> personas) {
        System.out.println("2. ObjectOutputStream - Serializa objetos:");
        
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("archivo_objectoutputstream.ser"))) {
            
            oos.writeObject(personas);
            oos.writeInt(42);
            oos.writeBoolean(true);
            
            System.out.println("   ✓ Objetos serializados automáticamente\n");
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Compara los tamaños de los archivos generados
     */
    private static void compararTamanosArchivos() {
        System.out.println("3. Comparación de tamaños:");
        
        File archivoFOS = new File("archivo_fileoutputstream.txt");
        File archivoOOS = new File("archivo_objectoutputstream.ser");
        
        if (archivoFOS.exists() && archivoOOS.exists()) {
            System.out.println("   FileOutputStream:  " + archivoFOS.length() + " bytes");
            System.out.println("   ObjectOutputStream: " + archivoOOS.length() + " bytes (mayor por metadatos)");
        }
    }

}

/**
 * Clase de ejemplo para demostrar serialización con ObjectOutputStream
 * Debe implementar Serializable para poder ser serializada
 */
class Persona implements Serializable {
    private static final long serialVersionUID = 1L; // Buena práctica para Serializable
    
    private String nombre;
    private int edad;
    private String profesion;
    
    public Persona(String nombre, int edad, String profesion) {
        this.nombre = nombre;
        this.edad = edad;
        this.profesion = profesion;
    }
    
    // Getters y toString
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getProfesion() { return profesion; }
    
    @Override
    public String toString() {
        return String.format("Persona{nombre='%s', edad=%d, profesion='%s'}", 
                           nombre, edad, profesion);
    }
}
