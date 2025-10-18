package com.ilerna.accesodatos.ejercicios.Ejercicio06_FicherosJSON;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;

/**
 * Clase para trabajar con JSON usando Gson
 * Paso 3: Usar Gson para serializar/deserializar lista de coches
 */
public class CochesGson {
    private static final String ARCHIVO_JSON = "coches_gson.json";
    private Gson gson;

    public CochesGson() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    /**
     * Paso 2: Crear un coche
     */
    private Coche crearCoche() {
        return new Coche("Seat", "Ibiza", "rojo", 2019);
    }

    /**
     * Serializar coche a JSON y guardar en archivo
     */
    public void serializarYGuardar(Coche coche) {
        try (FileWriter writer = new FileWriter(ARCHIVO_JSON)) {
            gson.toJson(coche, writer);
            System.out.println("Gson: Coche serializado y guardado en " + ARCHIVO_JSON);
        } catch (IOException e) {
            System.err.println("Error al serializar con Gson: " + e.getMessage());
        }
    }

    /**
     * Leer archivo JSON y deserializar a coche
     */
    public Coche leerYDeserializar() {
        Coche coche;
        
        try (Reader reader = new FileReader(ARCHIVO_JSON)) {
            coche = gson.fromJson(reader, Coche.class);
            
            System.out.println("Gson: Coche leído y deserializado desde " + ARCHIVO_JSON);
            return coche;
            
        } catch (IOException e) {
            System.err.println("Error al deserializar con Gson: " + e.getMessage());
            return null;
        }
    }

    /**
     * Imprimir los datos para verificar
     */
    public void imprimirCoche(Coche coche, String titulo) {
        System.out.println("\n" + titulo);
        if (coche == null) {
            System.out.println("El coche es null");
        } else {
            System.out.println(coche);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("===== DEMOSTRACIÓN JSON CON GSON =====");

        CochesGson demo = new CochesGson();

        // Paso 2: Crear un coche
        Coche cocheOriginal = demo.crearCoche();
        demo.imprimirCoche(cocheOriginal, "COCHE ORIGINAL (Gson):");

        // Serializar y guardar
        demo.serializarYGuardar(cocheOriginal);

        // Leer y deserializar
        Coche cocheLeido = demo.leerYDeserializar();
        demo.imprimirCoche(cocheLeido, "COCHE LEÍDO DESDE JSON (Gson):");

        // Verificar que los datos son correctos
        if (cocheLeido != null) {
            boolean sonIguales = cocheOriginal.getMarca().equals(cocheLeido.getMarca()) &&
                               cocheOriginal.getModelo().equals(cocheLeido.getModelo()) &&
                               cocheOriginal.getColor().equals(cocheLeido.getColor()) &&
                               cocheOriginal.getYear() == cocheLeido.getYear();
            
            if (sonIguales) {
                System.out.println("Verificación: Los datos del coche coinciden perfectamente");
            } else {
                System.out.println("Verificación: Los datos del coche NO coinciden");
            }
        }
    }
}