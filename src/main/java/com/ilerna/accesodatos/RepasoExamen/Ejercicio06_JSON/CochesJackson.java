package com.ilerna.accesodatos.RepasoExamen.Ejercicio06_JSON;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación usando Jackson para serialización/deserialización JSON
 */
public class CochesJackson {
    
    private static final String ARCHIVO_JSON = "coches_jackson.json";
    private ObjectMapper objectMapper;
    
    public CochesJackson() {
        this.objectMapper = new ObjectMapper();
        // Configurar formato bonito para el JSON
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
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
        try {
            objectMapper.writeValue(new File(ARCHIVO_JSON), coches);
            System.out.println("✓ Jackson: Lista de coches serializada y guardada en " + ARCHIVO_JSON);
        } catch (IOException e) {
            System.err.println("✗ Error al serializar con Jackson: " + e.getMessage());
        }
    }
    
    /**
     * Leer archivo JSON y deserializar a lista de coches
     */
    public List<Coche> leerYDeserializar() {
        try {
            File archivo = new File(ARCHIVO_JSON);
            if (!archivo.exists()) {
                System.err.println("✗ El archivo " + ARCHIVO_JSON + " no existe");
                return new ArrayList<>();
            }

            // Usar TypeReference para manejar List<Coche>
            List<Coche> coches = objectMapper.readValue(
                archivo, 
                new TypeReference<List<Coche>>() {}
            );
            
            System.out.println("✓ Jackson: Lista de coches leída y deserializada desde " + ARCHIVO_JSON);
            return coches;
            
        } catch (IOException e) {
            System.err.println("✗ Error al deserializar con Jackson: " + e.getMessage());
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
        System.out.println("===== DEMOSTRACIÓN JSON CON JACKSON =====");

        CochesJackson demo = new CochesJackson();

        // Crear lista de coches
        List<Coche> cochesOriginales = demo.crearListaCoches();
        demo.imprimirCoches(cochesOriginales, "COCHES ORIGINALES (Jackson):");

        // Serializar y guardar
        demo.serializarYGuardar(cochesOriginales);

        // Leer y deserializar
        List<Coche> cochesLeidos = demo.leerYDeserializar();
        demo.imprimirCoches(cochesLeidos, "COCHES LEÍDOS DESDE JSON (Jackson):");

        // Verificar que los datos son correctos
        demo.verificarDatos(cochesOriginales, cochesLeidos);
    }
}
