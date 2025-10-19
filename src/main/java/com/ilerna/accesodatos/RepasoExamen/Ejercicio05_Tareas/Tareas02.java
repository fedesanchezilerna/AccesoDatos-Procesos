package com.ilerna.accesodatos.RepasoExamen.Ejercicio05_Tareas;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

/**
 * src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas.xml
 * • Lea el XML con DOM.
 * • Añada una nueva tarea con:
 * • id=3
 * • descripción: Enviar informe
 * • prioridad: alta
 * • Guarde el resultado como
 * tareas_actualizadas.xml.
 */

public class Tareas02 {
    
    private static final String ARCHIVO_ORIGEN = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas.xml";
    private static final String ARCHIVO_DESTINO = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio05_Tareas/tareas_actualizadas.xml";
    
    /**
     * Procesa el archivo XML usando DOM, añade una nueva tarea y guarda el resultado
     */
    public static void procesarConDOM(String archivoOrigen, String archivoDestino) {
        try {
            File archivoXml = new File(archivoOrigen);
            if (!archivoXml.exists()) {
                System.err.println("Error: El archivo " + archivoOrigen + " no existe.");
                return;
            }
            
            System.out.println("Procesando archivo: " + archivoXml.getAbsolutePath());
            System.out.println("=== PROCESAMIENTO CON DOM ===\n");
            
            // 1. Crear DocumentBuilder y parsear el XML
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(archivoXml);
            doc.getDocumentElement().normalize();
            
            // 2. Mostrar información inicial
            NodeList tareasIniciales = doc.getElementsByTagName("tarea");
            System.out.println("Tareas iniciales: " + tareasIniciales.getLength());
            
            // Mostrar tareas existentes
            System.out.println("\nTareas existentes:");
            for (int i = 0; i < tareasIniciales.getLength(); i++) {
                Node nodoTarea = tareasIniciales.item(i);
                if (nodoTarea.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) nodoTarea;
                    String id = elemento.getAttribute("id");
                    String descripcion = elemento.getElementsByTagName("descripcion").item(0).getTextContent();
                    String prioridad = elemento.getElementsByTagName("prioridad").item(0).getTextContent();
                    System.out.println("  ID: " + id + ", Descripción: " + descripcion + ", Prioridad: " + prioridad);
                }
            }
            
            // 3. Crear nueva tarea
            System.out.println("\nAñadiendo nueva tarea...");
            Element nuevaTarea = doc.createElement("tarea");
            nuevaTarea.setAttribute("id", "3");
            
            // Crear elemento descripción
            Element descripcion = doc.createElement("descripcion");
            descripcion.appendChild(doc.createTextNode("Enviar informe"));
            nuevaTarea.appendChild(descripcion);
            
            // Crear elemento prioridad
            Element prioridad = doc.createElement("prioridad");
            prioridad.appendChild(doc.createTextNode("alta"));
            nuevaTarea.appendChild(prioridad);
            
            // 4. Añadir la nueva tarea al elemento raíz
            Element elementoRaiz = doc.getDocumentElement();
            elementoRaiz.appendChild(nuevaTarea);
            
            System.out.println("✓ Nueva tarea añadida: ID=3, Descripción=Enviar informe, Prioridad=alta");
            
            // 5. Mostrar información final
            NodeList tareasFinales = doc.getElementsByTagName("tarea");
            System.out.println("\nTareas después de añadir: " + tareasFinales.getLength());
            
            // Mostrar todas las tareas
            System.out.println("\nTodas las tareas:");
            for (int i = 0; i < tareasFinales.getLength(); i++) {
                Node nodoTarea = tareasFinales.item(i);
                if (nodoTarea.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) nodoTarea;
                    String id = elemento.getAttribute("id");
                    String descripcionTexto = elemento.getElementsByTagName("descripcion").item(0).getTextContent();
                    String prioridadTexto = elemento.getElementsByTagName("prioridad").item(0).getTextContent();
                    System.out.println("  ID: " + id + ", Descripción: " + descripcionTexto + ", Prioridad: " + prioridadTexto);
                }
            }
            
            // 6. Guardar el documento modificado
            guardarDocumento(doc, archivoDestino);
            
        } catch (Exception e) {
            System.err.println("Error procesando con DOM: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Guarda el documento DOM en un archivo XML
     */
    private static void guardarDocumento(Document doc, String archivoDestino) {
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            
            // Configurar formato de salida
            transformer.setOutputProperty(javax.xml.transform.OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(javax.xml.transform.OutputKeys.ENCODING, "UTF-8");
            
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(archivoDestino));
            
            transformer.transform(source, result);
            
            System.out.println("\n✓ Documento guardado exitosamente en: " + archivoDestino);
            
        } catch (Exception e) {
            System.err.println("Error guardando el documento: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== TAREAS02: PROCESAMIENTO CON DOM ===\n");
        procesarConDOM(ARCHIVO_ORIGEN, ARCHIVO_DESTINO);
    }
}
