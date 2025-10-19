package com.ilerna.accesodatos.RepasoExamen.Ejercicio04_DAX_DOM_JAX;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.annotation.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.List;

/**
 * src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio04_DAX_DOM_JAX/estudiantes.xml
 * Lee con SAX, recorre y modifica con DOM y mapea objetos java con JAXB. En cada uno, recoge la edad de los
 * que han estudiado Ingenieria.
 */

public class LecturaDAXDOMJAXB {
    
    private static final String ARCHIVO_XML = "src/main/java/com/ilerna/accesodatos/RepasoExamen/Ejercicio04_DAX_DOM_JAX/estudiantes.xml";
    
    public static void main(String[] args) {
        File archivo = new File(ARCHIVO_XML);
        if (!archivo.exists()) {
            System.err.println("Error: El archivo " + ARCHIVO_XML + " no existe.");
            return;
        }
        System.out.println("\n=== EJERCICIO 04: Lectura DAX DOM JAXB ===");
        System.out.println("Procesando archivo: " + archivo.getAbsolutePath());

        System.out.println("\n=== PROCESAMIENTO CON SAX ===");
        procesarConSAX(ARCHIVO_XML);
        
        System.out.println("\n=== PROCESAMIENTO CON DOM ===");
        procesarConDOM(ARCHIVO_XML);
        
        System.out.println("\n=== PROCESAMIENTO CON JAKARTA XML BINDING (JAXB) ===");
        procesarConJAXB(ARCHIVO_XML);
    }
    
    /**
     * Procesamiento con SAX - Lectura secuencial
     * SAX procesa el XML de forma secuencial, evento por evento, sin cargar to do en memoria.
     * Ideal para archivos grandes o cuando solo necesitas información específica.
     */
    public static void procesarConSAX(String archivo) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            
            parser.parse(new File(archivo), new DefaultHandler() {
                boolean esNombre = false, esEdad = false, esCarrera = false;
                String nombreActual = "";
                int edadActual = 0;
                String carreraActual = "";

                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) {
                    switch (qName) {
                        case "nombre": esNombre = true; break;
                        case "edad": esEdad = true; break;
                        case "carrera": esCarrera = true; break;
                    }
                }
                
                @Override
                public void characters(char[] ch, int start, int length) {
                    String contenido = new String(ch, start, length).trim();
                    if (!contenido.isEmpty()) {
                        if (esNombre) nombreActual = contenido;
                        if (esEdad) edadActual = Integer.parseInt(contenido);
                        if (esCarrera) carreraActual = contenido;
                    }
                }
                
                @Override
                public void endElement(String uri, String localName, String qName) {
                    if (qName.equals("estudiante")) {
                        if (carreraActual.equals("Ingeniería")) {
                            System.out.println("SAX - Estudiante de Ingeniería: " + nombreActual + ", Edad: " + edadActual);
                        }
                        // Reiniciar variables para el siguiente estudiante
                        nombreActual = "";
                        edadActual = 0;
                        carreraActual = "";
                    }
                    esNombre = esEdad = esCarrera = false;
                }
            });
            
        } catch (Exception e) {
            System.err.println("Error procesando con SAX: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Procesamiento con DOM - Navegación por árbol
     * DOM carga todo el XML en memoria como un árbol de nodos,
     * permitiendo navegación completa y modificaciones.
     */
    public static void procesarConDOM(String archivo) {
        try {
            File archivoXml = new File(archivo);
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            
            // Parsear el archivo XML y crear el Document (árbol en memoria)
            Document doc = db.parse(archivoXml);
            doc.getDocumentElement().normalize(); // elimina nodos de texto vacíos, combina adyacentes
            
            // Obtener y mostrar el elemento raíz del documento
            System.out.println("Elemento raíz: " + doc.getDocumentElement().getNodeName());
            
            // Buscar todos los elementos con tag "estudiante"
            NodeList nodeList = doc.getElementsByTagName("estudiante");
            System.out.println("Número de estudiantes encontrados: " + nodeList.getLength());
            
            // Iterar estudiantes encontrados
            for (int i = 0; i < nodeList.getLength(); i++) {
                // Obtener el nodo actual de la lista
                Node node = nodeList.item(i);
                
                // Verificar que el nodo sea de tipo ELEMENT_NODE (no texto, comentario, etc.)
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    // Convertir Node > Element para acceder a métodos específicos
                    Element elemento = (Element) node;

                    // Extraer el texto de cada elemento hijo usando getElementsByTagName
                    String nombre = elemento.getElementsByTagName("nombre").item(0).getTextContent();
                    String edad = elemento.getElementsByTagName("edad").item(0).getTextContent();
                    String carrera = elemento.getElementsByTagName("carrera").item(0).getTextContent();

                    System.out.println("DOM - Procesando: " + nombre + ", carrera: [" + carrera + "]");
                    
                    // Filtrar estudiantes de ingeniería y mostrar info
                    if (carrera.equals("Ingeniería")) {
                        System.out.println("DOM - Estudiante de Ingeniería: " + nombre + ", Edad: " + edad);
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error procesando con DOM: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Procesamiento con Jakarta XML Binding (JAXB) - Mapeo automático a objetos
     * JAXB convierte automáticamente XML a objetos Java usando anotaciones.
     */
    public static void procesarConJAXB(String archivo) {
        try {
            // 1. Crear contexto JAXB para la clase raíz (Estudiantes)
            JAXBContext context = JAXBContext.newInstance(Estudiantes.class);
            
            // 2. Crear Unmarshaller para convertir XML -> Objetos Java
            //    Marshaller para operación inversa: Objetos -> XML
            Unmarshaller unmarshaller = context.createUnmarshaller();
            
            // 3. Deserializar (unmarshal) el XML directamente a objeto Estudiantes
            //    JAXB lee XML > crea automáticamente objetos usando las anotaciones
            //    @XmlRootElement, @XmlElement, @XmlAttribute, etc.
            Estudiantes estudiantes = (Estudiantes) unmarshaller.unmarshal(new File(archivo));
            
            System.out.println("Estudiantes procesados con Jakarta XML Binding:");
            
            // 4. Iterar por la lista de estudiantes (objetos Java completos)
            //    No se parsea nada >>> POJOs (Plain Old Java Objects)
            for (Estudiante estudiante : estudiantes.getEstudiante()) {
                System.out.println("JAXB - Procesando: " + estudiante.getNombre() + ", carrera: [" + estudiante.getCarrera() + "]");
                
                if (estudiante.getCarrera().equals("Ingeniería")) {
                    System.out.println("JAXB - Estudiante de Ingeniería: " + estudiante.getNombre() + 
                                     ", Edad: " + estudiante.getEdad());
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error procesando con Jakarta XML Binding: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // JAKARTA XML BINDING (JAXB) ANNOTATED CLASSES
    
    /**
     * Clase que representa el elemento raíz <estudiantes> del XML.
     * Las anotaciones JAXB indican cómo mapear esta clase al XML.
     */
    @XmlRootElement(name = "estudiantes")  // Mapea esta clase al elemento raíz <estudiantes>
    @XmlAccessorType(XmlAccessType.FIELD)  // JAXB accede directamente a los campos (no getters/setters)
    public static class Estudiantes {
        
        // Mapea la lista al elemento <estudiante> repetido dentro de <estudiantes>
        @XmlElement(name = "estudiante")
        private List<Estudiante> estudiante;
        
        // Getter para acceder a la lista de estudiantes
        public List<Estudiante> getEstudiante() { 
            return estudiante; 
        }

        // Setter para establecer la lista de estudiantes
        public void setEstudiante(List<Estudiante> estudiante) {
            this.estudiante = estudiante; 
        }
    }
    
    /**
     * Clase que representa cada elemento <estudiante> individual del XML.
     * Mapea automáticamente los elementos hijos y atributos.
     */
    @XmlRootElement  // Indica que puede ser elemento raíz (opcional)
    @XmlAccessorType(XmlAccessType.FIELD)  // Acceso directo a campos
    public static class Estudiante {
        @XmlAttribute
        private int id;
        private String nombre;
        private int edad;
        private String carrera;

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        
        public int getEdad() { return edad; }
        public void setEdad(int edad) { this.edad = edad; }
        
        public String getCarrera() { return carrera; }
        public void setCarrera(String carrera) { this.carrera = carrera; }
    }
}
