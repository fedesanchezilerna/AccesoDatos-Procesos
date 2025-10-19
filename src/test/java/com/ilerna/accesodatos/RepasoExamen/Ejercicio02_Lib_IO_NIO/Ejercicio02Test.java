package com.ilerna.accesodatos.RepasoExamen.Ejercicio02_Lib_IO_NIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para Ejercicio02 - Operaciones IO vs NIO
 */
public class Ejercicio02Test {
    
    @TempDir
    Path tempDir;
    
    private String directorioOrigen;
    private String directorioDestino;
    private String archivoPrueba;
    private String contenidoPrueba;
    
    @BeforeEach
    void setUp() throws IOException {
        directorioOrigen = tempDir.resolve("origen").toString();
        directorioDestino = tempDir.resolve("destino").toString();
        archivoPrueba = directorioOrigen + "/archivo_prueba.txt";
        contenidoPrueba = "Contenido de prueba para operaciones IO y NIO";
        
        // Crear directorio origen
        Files.createDirectories(Paths.get(directorioOrigen));
    }
    
    @AfterEach
    void tearDown() {
        // Limpieza automática por @TempDir
    }
    
    // ========== PRUEBAS PARA OPERACIONES IO ==========
    
    @Test
    void testOperacionesIO_CrearArchivo() {
        boolean resultado = Ejercicio02.OperacionesIO.crearArchivo(archivoPrueba, contenidoPrueba);
        
        assertTrue(resultado, "Crear archivo con IO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoPrueba)), "El archivo debería existir después de crearlo");
        
        try {
            String contenidoLeido = Files.readString(Paths.get(archivoPrueba));
            assertEquals(contenidoPrueba, contenidoLeido, "El contenido del archivo debería coincidir");
        } catch (IOException e) {
            fail("Error leyendo el archivo creado: " + e.getMessage());
        }
    }
    
    @Test
    void testOperacionesIO_CopiarArchivo() throws IOException {
        // Crear archivo origen
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        String archivoDestino = directorioDestino + "/copia_io.txt";
        boolean resultado = Ejercicio02.OperacionesIO.copiarArchivo(archivoPrueba, archivoDestino);
        
        assertTrue(resultado, "Copiar archivo con IO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoDestino)), "El archivo destino debería existir");
        
        // Verificar que el contenido es idéntico
        String contenidoOriginal = Files.readString(Paths.get(archivoPrueba));
        String contenidoCopia = Files.readString(Paths.get(archivoDestino));
        assertEquals(contenidoOriginal, contenidoCopia, "El contenido de la copia debería ser idéntico");
    }
    
    @Test
    void testOperacionesIO_MoverArchivo() throws IOException {
        // Crear archivo origen
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        String archivoDestino = directorioDestino + "/movido_io.txt";
        boolean resultado = Ejercicio02.OperacionesIO.moverArchivo(archivoPrueba, archivoDestino);
        
        assertTrue(resultado, "Mover archivo con IO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoDestino)), "El archivo destino debería existir");
        assertFalse(Files.exists(Paths.get(archivoPrueba)), "El archivo origen no debería existir después de mover");
        
        // Verificar contenido
        String contenidoMovido = Files.readString(Paths.get(archivoDestino));
        assertEquals(contenidoPrueba, contenidoMovido, "El contenido del archivo movido debería ser correcto");
    }
    
    // ========== PRUEBAS PARA OPERACIONES NIO ==========
    
    @Test
    void testOperacionesNIO_CrearArchivo() {
        boolean resultado = Ejercicio02.OperacionesNIO.crearArchivo(archivoPrueba, contenidoPrueba);
        
        assertTrue(resultado, "Crear archivo con NIO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoPrueba)), "El archivo debería existir después de crearlo");
        
        try {
            String contenidoLeido = Files.readString(Paths.get(archivoPrueba));
            assertEquals(contenidoPrueba, contenidoLeido, "El contenido del archivo debería coincidir");
        } catch (IOException e) {
            fail("Error leyendo el archivo creado: " + e.getMessage());
        }
    }
    
    @Test
    void testOperacionesNIO_CopiarArchivo() throws IOException {
        // Crear archivo origen
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        String archivoDestino = directorioDestino + "/copia_nio.txt";
        boolean resultado = Ejercicio02.OperacionesNIO.copiarArchivo(archivoPrueba, archivoDestino);
        
        assertTrue(resultado, "Copiar archivo con NIO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoDestino)), "El archivo destino debería existir");
        
        // Verificar que el contenido es idéntico
        String contenidoOriginal = Files.readString(Paths.get(archivoPrueba));
        String contenidoCopia = Files.readString(Paths.get(archivoDestino));
        assertEquals(contenidoOriginal, contenidoCopia, "El contenido de la copia debería ser idéntico");
    }
    
    @Test
    void testOperacionesNIO_MoverArchivo() throws IOException {
        // Crear archivo origen
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        String archivoDestino = directorioDestino + "/movido_nio.txt";
        boolean resultado = Ejercicio02.OperacionesNIO.moverArchivo(archivoPrueba, archivoDestino);
        
        assertTrue(resultado, "Mover archivo con NIO debería ser exitoso");
        assertTrue(Files.exists(Paths.get(archivoDestino)), "El archivo destino debería existir");
        assertFalse(Files.exists(Paths.get(archivoPrueba)), "El archivo origen no debería existir después de mover");
        
        // Verificar contenido
        String contenidoMovido = Files.readString(Paths.get(archivoDestino));
        assertEquals(contenidoPrueba, contenidoMovido, "El contenido del archivo movido debería ser correcto");
    }
    
    // ========== PRUEBAS PARA UTILIDADES ==========
    
    @Test
    void testUtilidades_ArchivoExiste() throws IOException {
        // Archivo que no existe
        assertFalse(Ejercicio02.Utilidades.archivoExiste(archivoPrueba), "Archivo no debería existir inicialmente");
        
        // Crear archivo
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        // Archivo que existe
        assertTrue(Ejercicio02.Utilidades.archivoExiste(archivoPrueba), "Archivo debería existir después de crearlo");
    }
    
    @Test
    void testUtilidades_ObtenerTamañoArchivo() throws IOException {
        // Archivo que no existe
        assertEquals(-1, Ejercicio02.Utilidades.obtenerTamañoArchivo(archivoPrueba), "Tamaño debería ser -1 para archivo inexistente");
        
        // Crear archivo
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        // Archivo que existe
        long tamañoEsperado = contenidoPrueba.getBytes().length;
        assertEquals(tamañoEsperado, Ejercicio02.Utilidades.obtenerTamañoArchivo(archivoPrueba), "Tamaño debería coincidir con el contenido");
    }
    
    // ========== PRUEBAS COMPARATIVAS IO vs NIO ==========
    
    @Test
    void testComparacionIO_vs_NIO_CrearArchivo() {
        String archivoIO = directorioOrigen + "/archivo_io.txt";
        String archivoNIO = directorioOrigen + "/archivo_nio.txt";
        
        boolean resultadoIO = Ejercicio02.OperacionesIO.crearArchivo(archivoIO, contenidoPrueba);
        boolean resultadoNIO = Ejercicio02.OperacionesNIO.crearArchivo(archivoNIO, contenidoPrueba);
        
        assertTrue(resultadoIO, "Crear archivo con IO debería ser exitoso");
        assertTrue(resultadoNIO, "Crear archivo con NIO debería ser exitoso");
        
        assertTrue(Files.exists(Paths.get(archivoIO)), "Archivo IO debería existir");
        assertTrue(Files.exists(Paths.get(archivoNIO)), "Archivo NIO debería existir");
    }
    
    @Test
    void testComparacionIO_vs_NIO_CopiarArchivo() throws IOException {
        // Crear archivo origen
        Files.write(Paths.get(archivoPrueba), contenidoPrueba.getBytes());
        
        String archivoCopiaIO = directorioDestino + "/copia_io.txt";
        String archivoCopiaNIO = directorioDestino + "/copia_nio.txt";
        
        boolean resultadoIO = Ejercicio02.OperacionesIO.copiarArchivo(archivoPrueba, archivoCopiaIO);
        boolean resultadoNIO = Ejercicio02.OperacionesNIO.copiarArchivo(archivoPrueba, archivoCopiaNIO);
        
        assertTrue(resultadoIO, "Copiar archivo con IO debería ser exitoso");
        assertTrue(resultadoNIO, "Copiar archivo con NIO debería ser exitoso");
        
        // Verificar que ambas copias son idénticas al original
        String contenidoOriginal = Files.readString(Paths.get(archivoPrueba));
        String contenidoCopiaIO = Files.readString(Paths.get(archivoCopiaIO));
        String contenidoCopiaNIO = Files.readString(Paths.get(archivoCopiaNIO));
        
        assertEquals(contenidoOriginal, contenidoCopiaIO, "Copia IO debería ser idéntica al original");
        assertEquals(contenidoOriginal, contenidoCopiaNIO, "Copia NIO debería ser idéntica al original");
    }
}
