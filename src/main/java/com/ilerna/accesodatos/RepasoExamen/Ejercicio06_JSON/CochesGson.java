package com.ilerna.accesodatos.RepasoExamen.Ejercicio06_JSON;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación usando Gson para serialización/deserialización JSON
 */
public class CochesGson {
    
    private static final String ARCHIVO_JSON = "coches_gson.json";
    private Gson gson;
    
    public CochesGson() {
        // Configurar Gson con formato bonito
        this.gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();
    }
    
    /**
     * Crear lista de coches según especificaciones
     */
    public List<Coche> crearListaCoches() {
        List<Coche> coches = new ArrayList<>();
        
        // Seat, Ibiza, rojo, 2019
        coches.add(new Coche("Seat", "Ibiza", "rojo", 2019));
        
        // Ford, Focus, gris, 2014
        coches.add(new Coche("Ford", "Focus", "gris", 2014));
        
        return coches;
    }
    
    /**
     * Serializar lista a JSON y guardar en archivo
     */
    public void serializarYGuardar(List<Coche> coches) {
        try (FileWriter writer = new FileWriter(ARCHIVO_JSON)) {
            gson.toJson(coches, writer);
            System.out.println("✓ Gson: Lista de coches serializada y guardada en " + ARCHIVO_JSON);
        } catch (IOException e) {
            System.err.println("✗ Error al serializar con Gson: " + e.getMessage());
        }
    }
    
    /**
     * Leer archivo JSON y deserializar a lista de coches
     */
    public List<Coche> leerYDeserializar() {
        try (Reader reader = new FileReader(ARCHIVO_JSON)) {
            // Usar TypeToken para manejar List<Coche>
            Type listType = new TypeToken<List<Coche>>(){}.getType();
            List<Coche> coches = gson.fromJson(reader, listType);
            
            System.out.println("✓ Gson: Lista de coches leída y deserializada desde " + ARCHIVO_JSON);
            return coches;
            
        } catch (IOException e) {
            System.err.println("✗ Error al deserializar con Gson: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Imprimir los datos para verificar
     */
    public void imprimirCoches(List<Coche> coches, String titulo) {
        System.out.println("\n" + titulo);
        if (coches.isEmpty()) {
            System.out.println("La lista está vacía");
        } else {
            for (int i = 0; i < coches.size(); i++) {
                System.out.println((i + 1) + ". " + coches.get(i));
            }
        }
        System.out.println();
    }
    
    /**
     * Verificar que los datos son correctos
     */
    public boolean verificarDatos(List<Coche> originales, List<Coche> leidos) {
        if (originales.size() != leidos.size()) {
            System.out.println("✗ Verificación: El número de coches NO coincide");
            return false;
        }
        
        for (int i = 0; i < originales.size(); i++) {
            if (!originales.get(i).equals(leidos.get(i))) {
                System.out.println("✗ Verificación: Los datos del coche " + (i + 1) + " NO coinciden");
                return false;
            }
        }
        
        System.out.println("✓ Verificación: Los datos de todos los coches coinciden perfectamente");
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("===== DEMOSTRACIÓN JSON CON GSON =====");

        CochesGson demo = new CochesGson();

        // Crear lista de coches
        List<Coche> cochesOriginales = demo.crearListaCoches();
        demo.imprimirCoches(cochesOriginales, "COCHES ORIGINALES (Gson):");

        // Serializar y guardar
        demo.serializarYGuardar(cochesOriginales);

        // Leer y deserializar
        List<Coche> cochesLeidos = demo.leerYDeserializar();
        demo.imprimirCoches(cochesLeidos, "COCHES LEÍDOS DESDE JSON (Gson):");

        // Verificar que los datos son correctos
        demo.verificarDatos(cochesOriginales, cochesLeidos);
    }
}
