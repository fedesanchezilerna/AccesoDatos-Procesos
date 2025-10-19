package com.ilerna.accesodatos.RepasoExamen.Ejercicio05_Tareas;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;

/**
 * src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas.xml
 * • Lea el archivo tareas.xml usando SAX.
 * • Imprima por consola:
 * • Cuántas tareas hay.
 * • Cuántas son de prioridad alta.
 */

public class Tareas01 {
    
    private static final String ARCHIVO_XML = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas.xml";
    
    /**
     * Handler personalizado para procesar el XML con SAX
     */
    private static class TareasHandler extends DefaultHandler {
        private int totalTareas = 0;
        private int tareasPrioridadAlta = 0;
        private boolean esPrioridad = false;
        private String prioridadActual = "";
        
        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) {
            if (qName.equals("tarea")) {
                totalTareas++;
                System.out.println("Procesando tarea " + totalTareas + " con ID: " + attributes.getValue("id"));
            } else if (qName.equals("prioridad")) {
                esPrioridad = true;
            }
        }
        
        @Override
        public void characters(char[] ch, int start, int length) {
            if (esPrioridad) {
                prioridadActual = new String(ch, start, length).trim();
            }
        }
        
        @Override
        public void endElement(String uri, String localName, String qName) {
            if (qName.equals("prioridad")) {
                esPrioridad = false;
                System.out.println("  Prioridad: " + prioridadActual);
                
                if (prioridadActual.equals("alta")) {
                    tareasPrioridadAlta++;
                }
            } else if (qName.equals("tarea")) {
                System.out.println("  --- Tarea procesada ---");
            }
        }
        
        public int getTotalTareas() {
            return totalTareas;
        }
        
        public int getTareasPrioridadAlta() {
            return tareasPrioridadAlta;
        }
    }
    
    /**
     * Procesa el archivo XML usando SAX
     */
    public static void procesarConSAX(String archivo) {
        try {
            File archivoXml = new File(archivo);
            if (!archivoXml.exists()) {
                System.err.println("Error: El archivo " + archivo + " no existe.");
                return;
            }
            
            System.out.println("Procesando archivo: " + archivoXml.getAbsolutePath());
            System.out.println("=== PROCESAMIENTO CON SAX ===\n");
            
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            
            TareasHandler handler = new TareasHandler();
            parser.parse(archivoXml, handler);
            
            // Mostrar resultados
            System.out.println("\n=== RESULTADOS ===");
            System.out.println("Total de tareas: " + handler.getTotalTareas());
            System.out.println("Tareas de prioridad alta: " + handler.getTareasPrioridadAlta());
            
        } catch (Exception e) {
            System.err.println("Error procesando con SAX: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== TAREAS01: PROCESAMIENTO CON SAX ===\n");
        procesarConSAX(ARCHIVO_XML);
    }
}
