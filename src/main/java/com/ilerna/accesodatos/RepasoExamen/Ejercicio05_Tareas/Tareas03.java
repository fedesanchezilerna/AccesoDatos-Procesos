package com.ilerna.accesodatos.RepasoExamen.Ejercicio05_Tareas;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.annotation.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas.xml
 * • Crea las clases Java correspondientes (Tarea, Tareas) con anotaciones JAXB.
 * • Lee tareas_actualizadas.xml usando JAXB.
 * • Añade desde código otra tarea:
 * • id=4, descripcion=Preparar presentación, prioridad=baja
 * • Vuelve a guardar to do en tareas_final.xml.
 */

public class Tareas03 {
    
    private static final String ARCHIVO_ORIGEN = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas_actualizadas.xml";
    private static final String ARCHIVO_DESTINO = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas_final.xml";
    
    /**
     * Procesa el archivo XML usando JAXB, añade una nueva tarea y guarda el resultado
     */
    public static void procesarConJAXB(String archivoOrigen, String archivoDestino) {
        try {
            File archivoXml = new File(archivoOrigen);
            if (!archivoXml.exists()) {
                System.err.println("Error: El archivo " + archivoOrigen + " no existe.");
                System.err.println("Asegúrate de ejecutar primero Tareas02 para crear tareas_actualizadas.xml");
                return;
            }
            
            System.out.println("Procesando archivo: " + archivoXml.getAbsolutePath());
            System.out.println("=== PROCESAMIENTO CON JAXB ===\n");
            
            // 1. Crear contexto JAXB
            JAXBContext context = JAXBContext.newInstance(Tareas.class);
            
            // 2. Crear Unmarshaller para leer XML -> Objetos Java
            Unmarshaller unmarshaller = context.createUnmarshaller();
            Tareas tareas = (Tareas) unmarshaller.unmarshal(archivoXml);
            
            // 3. Mostrar información inicial
            System.out.println("Tareas iniciales: " + tareas.getTarea().size());
            System.out.println("\nTareas existentes:");
            for (Tarea tarea : tareas.getTarea()) {
                System.out.println("  ID: " + tarea.getId() + 
                                 ", Descripción: " + tarea.getDescripcion() + 
                                 ", Prioridad: " + tarea.getPrioridad());
            }
            
            // 4. Crear nueva tarea
            System.out.println("\nAñadiendo nueva tarea...");
            Tarea nuevaTarea = new Tarea();
            nuevaTarea.setId(4);
            nuevaTarea.setDescripcion("Preparar presentación");
            nuevaTarea.setPrioridad("baja");
            
            // 5. Añadir la nueva tarea a la lista
            tareas.getTarea().add(nuevaTarea);
            
            System.out.println("✓ Nueva tarea añadida: ID=4, Descripción=Preparar presentación, Prioridad=baja");
            
            // 6. Mostrar información final
            System.out.println("\nTareas después de añadir: " + tareas.getTarea().size());
            System.out.println("\nTodas las tareas:");
            for (Tarea tarea : tareas.getTarea()) {
                System.out.println("  ID: " + tarea.getId() + 
                                 ", Descripción: " + tarea.getDescripcion() + 
                                 ", Prioridad: " + tarea.getPrioridad());
            }
            
            // 7. Guardar el documento modificado usando Marshaller
            guardarConJAXB(tareas, archivoDestino);
            
        } catch (Exception e) {
            System.err.println("Error procesando con JAXB: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Guarda el objeto Java como XML usando JAXB Marshaller
     */
    private static void guardarConJAXB(Tareas tareas, String archivoDestino) {
        try {
            JAXBContext context = JAXBContext.newInstance(Tareas.class);
            Marshaller marshaller = context.createMarshaller();
            
            // Configurar formato de salida
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
            
            // Guardar en archivo
            marshaller.marshal(tareas, new File(archivoDestino));
            
            System.out.println("\n✓ Documento guardado exitosamente en: " + archivoDestino);
            
        } catch (Exception e) {
            System.err.println("Error guardando con JAXB: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== TAREAS03: PROCESAMIENTO CON JAXB ===\n");
        procesarConJAXB(ARCHIVO_ORIGEN, ARCHIVO_DESTINO);
    }
    
    // CLASES JAXB ANNOTATED
    
    /**
     * Clase que representa el elemento raíz <tareas> del XML
     */
    @XmlRootElement(name = "tareas")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Tareas {
        
        @XmlElement(name = "tarea")
        private List<Tarea> tarea = new ArrayList<>();
        
        public List<Tarea> getTarea() {
            return tarea;
        }
        
        public void setTarea(List<Tarea> tarea) {
            this.tarea = tarea;
        }
    }
    
    /**
     * Clase que representa cada elemento <tarea> individual del XML
     */
    @XmlRootElement
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Tarea {
        
        @XmlAttribute
        private int id;
        
        private String descripcion;
        private String prioridad;
        
        // Constructor por defecto requerido por JAXB
        public Tarea() {}
        
        // Constructor con parámetros
        public Tarea(int id, String descripcion, String prioridad) {
            this.id = id;
            this.descripcion = descripcion;
            this.prioridad = prioridad;
        }
        
        // Getters y Setters
        public int getId() {
            return id;
        }
        
        public void setId(int id) {
            this.id = id;
        }
        
        public String getDescripcion() {
            return descripcion;
        }
        
        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }
        
        public String getPrioridad() {
            return prioridad;
        }
        
        public void setPrioridad(String prioridad) {
            this.prioridad = prioridad;
        }
        
        @Override
        public String toString() {
            return "Tarea{" +
                   "id=" + id +
                   ", descripcion='" + descripcion + '\'' +
                   ", prioridad='" + prioridad + '\'' +
                   '}';
        }
    }
}
