package com.ilerna.accesodatos.ejercicios.Ejercicio06_FicherosJSON;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para trabajar con JSON usando Jackson
 * Paso 3: Usar Jackson para serializar/deserializar lista de coches
 */
public class CochesJackson {
    private static final String ARCHIVO_JSON = "coches_jackson.json";
    private ObjectMapper objectMapper;

    public CochesJackson() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Paso 2: Crear lista de coches
     */
    private List<Coche> crearListaCoches() {
        List<Coche> coches = new ArrayList<>();
        
        coches.add(new Coche("Seat", "Ibiza", "rojo", 2019));
        coches.add(new Coche("Ford", "Focus", "gris", 2014));
        
        return coches;
    }

    /**
     * Serializar lista a JSON y guardar en archivo
     */
    public void serializarYGuardar(List<Coche> coches) {
        try {
            objectMapper.writeValue(new File(ARCHIVO_JSON), coches);
            System.out.println("Jackson: Lista de coches serializada y guardada en " + ARCHIVO_JSON);
        } catch (IOException e) {
            System.err.println("Error al serializar con Jackson: " + e.getMessage());
        }
    }

    /**
     * Leer archivo JSON y deserializar a lista de coches
     */
    public List<Coche> leerYDeserializar() {
        try {
            File archivo = new File(ARCHIVO_JSON);
            if (!archivo.exists()) {
                System.err.println("El archivo " + ARCHIVO_JSON + " no existe");
                return new ArrayList<>();
            }

            TypeFactory typeFactory = objectMapper.getTypeFactory();
            List<Coche> coches = objectMapper.readValue(
                archivo, 
                typeFactory.constructCollectionType(List.class, Coche.class)
            );
            
            System.out.println("Jackson: Lista de coches leída y deserializada desde " + ARCHIVO_JSON);
            return coches;
            
        } catch (IOException e) {
            System.err.println("Error al deserializar con Jackson: " + e.getMessage());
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

    public static void main(String[] args) {
        System.out.println("===== DEMOSTRACIÓN JSON CON JACKSON =====");

        CochesJackson demo = new CochesJackson();

        // Paso 2: Crear lista de coches
        List<Coche> cochesOriginales = demo.crearListaCoches();
        demo.imprimirCoches(cochesOriginales, "COCHES ORIGINALES (Jackson):");

        // Serializar y guardar
        demo.serializarYGuardar(cochesOriginales);

        // Leer y deserializar
        List<Coche> cochesLeidos = demo.leerYDeserializar();
        demo.imprimirCoches(cochesLeidos, "COCHES LEÍDOS DESDE JSON (Jackson):");

        // Verificar que los datos son correctos
        if (cochesOriginales.size() == cochesLeidos.size()) {
            System.out.println("Verificación: El número de coches coincide");
        } else {
            System.out.println("Verificación: El número de coches NO coincide");
        }
    }
}