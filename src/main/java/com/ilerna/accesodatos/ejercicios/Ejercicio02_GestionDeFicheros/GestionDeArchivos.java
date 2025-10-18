package com.ilerna.accesodatos.ejercicios.Ejercicio02_GestionDeFicheros;

import java.io.IOException;

public class GestionDeArchivos {

    public static void main(String[] args) {
//        System.out.println("===== CREAR java.io =====");
//        IOLibraryCreate();
//        System.out.println("\n===== CREAR java.nio =====");
//        NIOLibraryCreate();

        System.out.println("\n===== LEER java.io =====");
        IOLibraryRead();
//        System.out.println("\n===== LEER java.nio =====");
//        NIOLibraryRead();
    }

    // Crea fichero con io.java
    private static void IOLibraryCreate() {
        try {
            java.io.File file = new java.io.File("src\\main\\java\\Ejercicio02_GestionDeFicheros\\NewFile.txt");
            file.createNewFile();
            System.out.println("File created: " + file.getName());
        } catch (IOException e) {
            System.err.println("Error creating file with java.io: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Crea fichero con nio.java
    private static void NIOLibraryCreate() {
        try {
            java.nio.file.Path path = java.nio.file.Paths
                    .get("src\\main\\java\\Ejercicio02_GestionDeFicheros\\NewFileNIO.txt");
            java.nio.file.Files.createFile(path);
            System.out.println("File created: " + path.getFileName());
        } catch (IOException e) {
            System.err.println("Error creating file with java.nio: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Lee fichero con io.java
    private static void IOLibraryRead() {
        try {
            java.io.File file = new java.io.File("src\\main\\java\\Ejercicio02_GestionDeFicheros\\FicheroEncoding.txt");

            try (java.io.FileInputStream fis = new java.io.FileInputStream(file);
                 java.io.InputStreamReader isr = new java.io.InputStreamReader(fis, "ISO-8859-2");
                 java.io.BufferedReader br = new java.io.BufferedReader(isr)) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file with java.io: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Lee fichero con nio.java
    private static void NIOLibraryRead() {
        try {
            java.nio.file.Path path = java.nio.file.Paths
                    .get("src\\main\\java\\Ejercicio02_GestionDeFicheros\\FicheroEncoding.txt");
            java.util.List<String> lines = java.nio.file.Files.readAllLines(path);
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file with java.nio: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
