package com.ilerna.accesodatos.RepasoExamen.Ejercicio01_CopiarImagen;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para Ejercicio01_Imagen
 */
public class Ejercicio01_ImagenTest {
    
    @TempDir
    Path tempDir;
    
    private String rutaOrigen;
    private String rutaDestino;
    
    @BeforeEach
    void setUp() throws IOException {
        // Crear un archivo de prueba temporal
        Path archivoPrueba = tempDir.resolve("imagen_prueba.jpg");
        Files.write(archivoPrueba, "contenido de prueba".getBytes());
        
        rutaOrigen = archivoPrueba.toString();
        rutaDestino = tempDir.resolve("imagen_prueba_copia.jpg").toString();
    }
    
    @AfterEach
    void tearDown() {
        // Limpiar archivos de prueba
        try {
            Files.deleteIfExists(Paths.get(rutaDestino));
        } catch (IOException e) {
            // Ignorar errores de limpieza
        }
    }
    
    @Test
    void testCopiarImagenExitoso() {
        // Ejecutar la copia
        boolean resultado = Ejercicio01_Imagen.copiarImagen(rutaOrigen, rutaDestino);
        
        // Verificar que la operación fue exitosa
        assertTrue(resultado, "La copia debería ser exitosa");
        
        // Verificar que el archivo destino existe
        assertTrue(Files.exists(Paths.get(rutaDestino)), "El archivo destino debería existir");
        
        // Verificar que los archivos son idénticos
        assertTrue(Ejercicio01_Imagen.verificarCopia(rutaOrigen, rutaDestino), 
                  "Los archivos deberían ser idénticos");
    }
    
    @Test
    void testCopiarImagenArchivoNoExiste() {
        String rutaInexistente = tempDir.resolve("archivo_inexistente.jpg").toString();
        
        // Intentar copiar un archivo que no existe
        boolean resultado = Ejercicio01_Imagen.copiarImagen(rutaInexistente, rutaDestino);
        
        // Verificar que la operación falló
        assertFalse(resultado, "La copia debería fallar cuando el archivo origen no existe");
        
        // Verificar que el archivo destino no se creó
        assertFalse(Files.exists(Paths.get(rutaDestino)), "El archivo destino no debería existir");
    }
    
    @Test
    void testVerificarCopiaArchivosIdenticos() throws IOException {
        // Crear archivos idénticos
        Files.write(Paths.get(rutaOrigen), "contenido idéntico".getBytes());
        Files.write(Paths.get(rutaDestino), "contenido idéntico".getBytes());
        
        // Verificar que son idénticos
        assertTrue(Ejercicio01_Imagen.verificarCopia(rutaOrigen, rutaDestino), 
                  "Los archivos idénticos deberían pasar la verificación");
    }
    
    @Test
    void testVerificarCopiaArchivosDiferentes() throws IOException {
        // Crear archivos con contenido diferente
        Files.write(Paths.get(rutaOrigen), "contenido original".getBytes());
        Files.write(Paths.get(rutaDestino), "contenido diferente".getBytes());
        
        // Verificar que no son idénticos
        assertFalse(Ejercicio01_Imagen.verificarCopia(rutaOrigen, rutaDestino), 
                   "Los archivos diferentes no deberían pasar la verificación");
    }
    
    @Test
    void testVerificarCopiaArchivoDestinoNoExiste() {
        // Verificar cuando el archivo destino no existe
        assertFalse(Ejercicio01_Imagen.verificarCopia(rutaOrigen, rutaDestino), 
                   "La verificación debería fallar cuando el archivo destino no existe");
    }
    
    @Test
    void testReEjecucionTestNoDaError() {
        // Primera ejecución
        boolean resultado1 = Ejercicio01_Imagen.copiarImagen(rutaOrigen, rutaDestino);
        assertTrue(resultado1, "Primera ejecución debería ser exitosa");
        
        // Eliminar archivo destino para simular re-ejecución
        try {
            Files.deleteIfExists(Paths.get(rutaDestino));
        } catch (IOException e) {
            fail("Error eliminando archivo para re-ejecución: " + e.getMessage());
        }
        
        // Segunda ejecución (re-ejecución)
        boolean resultado2 = Ejercicio01_Imagen.copiarImagen(rutaOrigen, rutaDestino);
        assertTrue(resultado2, "Re-ejecución debería ser exitosa");
        
        // Verificar que la segunda copia también es correcta
        assertTrue(Ejercicio01_Imagen.verificarCopia(rutaOrigen, rutaDestino), 
                  "La re-ejecución debería producir una copia idéntica");
    }
}

