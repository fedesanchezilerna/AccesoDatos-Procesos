package com.ilerna.accesodatos.RepasoExamen.Ejercicio06_JSON;

import java.util.List;

/**
 * Clase principal que demuestra ambas implementaciones (Jackson y Gson)
 */
public class DemoJSON {
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    DEMOSTRACIÓN COMPLETA JSON");
        System.out.println("    Jackson vs Gson");
        System.out.println("==========================================\n");
        
        // Demostrar Jackson
        System.out.println("1. EJECUTANDO DEMOSTRACIÓN CON JACKSON");
        System.out.println("=====================================");
        CochesJackson.main(new String[]{});
        
        System.out.println("\n\n");
        
        // Demostrar Gson
        System.out.println("2. EJECUTANDO DEMOSTRACIÓN CON GSON");
        System.out.println("==================================");
        CochesGson.main(new String[]{});
        
        System.out.println("\n\n");
        
        // Comparación final
        System.out.println("3. COMPARACIÓN FINAL");
        System.out.println("===================");
        compararImplementaciones();
        
        System.out.println("\n==========================================");
        System.out.println("    DEMOSTRACIÓN COMPLETADA");
        System.out.println("    Revisa los archivos JSON generados:");
        System.out.println("    - coches_jackson.json");
        System.out.println("    - coches_gson.json");
        System.out.println("    - respuestas.txt");
        System.out.println("==========================================");
    }
    
    /**
     * Compara ambas implementaciones
     */
    private static void compararImplementaciones() {
        CochesJackson jacksonDemo = new CochesJackson();
        CochesGson gsonDemo = new CochesGson();
        
        // Crear listas idénticas
        List<Coche> cochesJackson = jacksonDemo.crearListaCoches();
        List<Coche> cochesGson = gsonDemo.crearListaCoches();
        
        System.out.println("Comparando implementaciones:");
        System.out.println("- Jackson: " + cochesJackson.size() + " coches");
        System.out.println("- Gson: " + cochesGson.size() + " coches");
        
        // Verificar que son idénticas
        boolean sonIdenticas = true;
        for (int i = 0; i < cochesJackson.size(); i++) {
            if (!cochesJackson.get(i).equals(cochesGson.get(i))) {
                sonIdenticas = false;
                break;
            }
        }
        
        if (sonIdenticas) {
            System.out.println("✓ Ambas implementaciones crean listas idénticas");
        } else {
            System.out.println("✗ Las implementaciones crean listas diferentes");
        }
        
        System.out.println("\nPara más detalles, consulta el archivo respuestas.txt");
    }
}
