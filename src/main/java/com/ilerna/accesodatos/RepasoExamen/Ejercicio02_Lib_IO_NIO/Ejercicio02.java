package com.ilerna.accesodatos.RepasoExamen.Ejercicio02_Lib_IO_NIO;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

/**
 * - Crea un fichero, lo copia y lo mueve con IO y otra con NIO.
 * - Utiliza los folders de:
 * - src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio02_Lib_IO_NIO/origen
 * - src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio02_Lib_IO_NIO/destino
 * - Programa las pruebas unitarias
 */

public class Ejercicio02 {

    private static final String DIRECTORIO_ORIGEN = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio02_Lib_IO_NIO/origen";
    private static final String DIRECTORIO_DESTINO = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio02_Lib_IO_NIO/destino";

    /**
     * OPERACIONES CON JAVA.IO
     */
    public static class OperacionesIO {

        /**
         * Crear un archivo usando java.io
         */
        public static boolean crearArchivo(String rutaArchivo, String contenido) {
            try (FileWriter writer = new FileWriter(rutaArchivo);
                 BufferedWriter bufferedWriter = new BufferedWriter(writer)) {

                bufferedWriter.write(contenido);
                bufferedWriter.flush();
                System.out.println("✓ Archivo creado con java.io: " + rutaArchivo);
                return true;

            } catch (IOException e) {
                System.err.println("Error creando archivo con java.io: " + e.getMessage());
                return false;
            }
        }

        /**
         * Copiar un archivo usando java.io
         */
        public static boolean copiarArchivo(String rutaOrigen, String rutaDestino) {
            try (FileInputStream fis = new FileInputStream(rutaOrigen);
                 FileOutputStream fos = new FileOutputStream(rutaDestino)) {

                byte[] buffer = new byte[8192];
                int bytesLeidos;

                while ((bytesLeidos = fis.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesLeidos);
                }

                fos.flush();
                System.out.println("✓ Archivo copiado con java.io: " + rutaOrigen + " -> " + rutaDestino);
                return true;

            } catch (IOException e) {
                System.err.println("Error copiando archivo con java.io: " + e.getMessage());
                return false;
            }
        }

        /**
         * Mover un archivo usando java.io (copiar y eliminar)
         */
        public static boolean moverArchivo(String rutaOrigen, String rutaDestino) {
            // Primero copiar
            if (!copiarArchivo(rutaOrigen, rutaDestino)) {
                return false;
            }

            // Luego eliminar el original
            File archivoOriginal = new File(rutaOrigen);
            if (archivoOriginal.delete()) {
                System.out.println("✓ Archivo movido con java.io: " + rutaOrigen + " -> " + rutaDestino);
                return true;
            } else {
                System.err.println("Error eliminando archivo original después de copiar");
                return false;
            }
        }
    }

    /**
     * OPERACIONES CON JAVA.NIO
     */
    public static class OperacionesNIO {

        /**
         * Crear un archivo usando java.nio
         */
        public static boolean crearArchivo(String rutaArchivo, String contenido) {
            try {
                Path path = Paths.get(rutaArchivo);

                // Crear directorio padre si no existe
                Files.createDirectories(path.getParent());

                // Crear el archivo
                Files.write(path, contenido.getBytes());
                System.out.println("✓ Archivo creado con java.nio: " + rutaArchivo);
                return true;

            } catch (IOException e) {
                System.err.println("Error creando archivo con java.nio: " + e.getMessage());
                return false;
            }
        }

        /**
         * Copiar un archivo usando java.nio
         */
        public static boolean copiarArchivo(String rutaOrigen, String rutaDestino) {
            try {
                Path origen = Paths.get(rutaOrigen);
                Path destino = Paths.get(rutaDestino);

                // Crear directorio destino si no existe
                Files.createDirectories(destino.getParent());

                // Copiar el archivo
                Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("✓ Archivo copiado con java.nio: " + rutaOrigen + " -> " + rutaDestino);
                return true;

            } catch (IOException e) {
                System.err.println("Error copiando archivo con java.nio: " + e.getMessage());
                return false;
            }
        }

        /**
         * Mover un archivo usando java.nio
         */
        public static boolean moverArchivo(String rutaOrigen, String rutaDestino) {
            try {
                Path origen = Paths.get(rutaOrigen);
                Path destino = Paths.get(rutaDestino);

                // Crear directorio destino si no existe
                Files.createDirectories(destino.getParent());

                // Mover el archivo
                Files.move(origen, destino, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("✓ Archivo movido con java.nio: " + rutaOrigen + " -> " + rutaDestino);
                return true;

            } catch (IOException e) {
                System.err.println("Error moviendo archivo con java.nio: " + e.getMessage());
                return false;
            }
        }
    }

    /**
     * UTILIDADES COMUNES
     */
    public static class Utilidades {

        /**
         * Crear directorios necesarios
         */
        public static void crearDirectorios() {
            try {
                Files.createDirectories(Paths.get(DIRECTORIO_ORIGEN));
                Files.createDirectories(Paths.get(DIRECTORIO_DESTINO));
                System.out.println("✓ Directorios creados: " + DIRECTORIO_ORIGEN + " y " + DIRECTORIO_DESTINO);
            } catch (IOException e) {
                System.err.println("Error creando directorios: " + e.getMessage());
            }
        }

        /**
         * Limpiar directorio destino
         */
        public static void limpiarDirectorioDestino() {
            try {
                Path destino = Paths.get(DIRECTORIO_DESTINO);
                if (Files.exists(destino)) {
                    Files.walkFileTree(destino, new SimpleFileVisitor<Path>() {
                        @Override
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                            Files.delete(file);
                            return FileVisitResult.CONTINUE;
                        }

                        @Override
                        public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                            if (!dir.equals(destino)) {
                                Files.delete(dir);
                            }
                            return FileVisitResult.CONTINUE;
                        }
                    });
                    System.out.println("✓ Directorio destino limpiado");
                }
            } catch (IOException e) {
                System.err.println("Error limpiando directorio destino: " + e.getMessage());
            }
        }

        /**
         * Verificar si un archivo existe
         */
        public static boolean archivoExiste(String rutaArchivo) {
            return Files.exists(Paths.get(rutaArchivo));
        }

        /**
         * Obtener tamaño de archivo
         */
        public static long obtenerTamañoArchivo(String rutaArchivo) {
            try {
                return Files.size(Paths.get(rutaArchivo));
            } catch (IOException e) {
                return -1;
            }
        }
    }

    /**
     * DEMOSTRACIÓN COMPLETA
     */
    public static void demostrarOperaciones() {
        System.out.println("=== DEMOSTRACIÓN DE OPERACIONES CON JAVA.IO Y JAVA.NIO ===\n");

        // Crear directorios
        Utilidades.crearDirectorios();

        // Limpiar directorio destino
        Utilidades.limpiarDirectorioDestino();

        String contenido = "Este es un archivo de prueba creado el " + java.time.LocalDateTime.now();
        String archivoOrigen = DIRECTORIO_ORIGEN + "/archivo_prueba.txt";
        String archivoCopiaIO = DIRECTORIO_DESTINO + "/copia_io.txt";
        String archivoCopiaNIO = DIRECTORIO_DESTINO + "/copia_nio.txt";
        String archivoMovidoIO = DIRECTORIO_DESTINO + "/movido_io.txt";
        String archivoMovidoNIO = DIRECTORIO_DESTINO + "/movido_nio.txt";

        System.out.println("\n--- CREAR ARCHIVOS ---");
        OperacionesIO.crearArchivo(archivoOrigen, contenido);
        OperacionesNIO.crearArchivo(archivoOrigen + "_nio", contenido);

        System.out.println("\n--- COPIAR ARCHIVOS ---");
        OperacionesIO.copiarArchivo(archivoOrigen, archivoCopiaIO);
        OperacionesNIO.copiarArchivo(archivoOrigen, archivoCopiaNIO);

        System.out.println("\n--- MOVER ARCHIVOS ---");
        OperacionesIO.moverArchivo(archivoOrigen + "_nio", archivoMovidoIO);
        OperacionesNIO.moverArchivo(archivoOrigen, archivoMovidoNIO);

        System.out.println("\n--- VERIFICACIÓN ---");
        System.out.println("Archivo original existe: " + Utilidades.archivoExiste(archivoOrigen));
        System.out.println("Copia IO existe: " + Utilidades.archivoExiste(archivoCopiaIO));
        System.out.println("Copia NIO existe: " + Utilidades.archivoExiste(archivoCopiaNIO));
        System.out.println("Movido IO existe: " + Utilidades.archivoExiste(archivoMovidoIO));
        System.out.println("Movido NIO existe: " + Utilidades.archivoExiste(archivoMovidoNIO));
    }

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 02: JAVA.IO vs JAVA.NIO ===");
        demostrarOperaciones();
    }
}
