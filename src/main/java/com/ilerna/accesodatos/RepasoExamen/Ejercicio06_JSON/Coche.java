package com.ilerna.accesodatos.RepasoExamen.Ejercicio06_JSON;

/**
 * Imagina que tienes una clase Coche con atributos básicos, y quieres:
 * • Crear una lista de coches en Java
 * • Convertir esa lista a JSON y guardarla en un archivo
 * • Leer el JSON desde el archivo y convertirlo de nuevo a objetos Java
 * • Imprimir los datos para verificar
 * Paso 1: Define la clase Coche
 * Paso 2: Crear lista de coches
 * Paso 3: Usa Jackson y Gson en dos clases distintas para
 * • Serializar lista a JSON
 * • Guardar en fichero coches_jackson.json.o coches_gson.json
 * • Leer fichero y deserializar
 *
 * Responder en respuestas.txt
 * • ¿Cuál te pareció más fácil de usar, Jackson o Gson? ¿Por qué?
 * • ¿Cómo cambia el JSON generado con ambas librerías?
 * • ¿Qué pasa si no tienes el constructor sin parámetros en la clase Coche?
 * • ¿Cómo se podría personalizar el nombre de las propiedades JSON en ambas librerías?
 * • ¿Qué ocurre si el JSON contiene campos adicionales no definidos en la clase Coche?
 *
 * Utilizar siguiente lista simple de coches:
 * Seat, Ibiza, rojo, 2019
 * Ford, Focus, gris, 2014
 */

public class Coche {
    private String marca;
    private String modelo;
    private String color;
    private int year;

    // Constructor por defecto (requerido por Jackson y Gson)
    public Coche() {
    }

    // Constructor con parámetros
    public Coche(String marca, String modelo, String color, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.year = year;
    }

    // Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Coche{" +
               "marca='" + marca + '\'' +
               ", modelo='" + modelo + '\'' +
               ", color='" + color + '\'' +
               ", year=" + year +
               '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Coche coche = (Coche) obj;
        return year == coche.year &&
               marca.equals(coche.marca) &&
               modelo.equals(coche.modelo) &&
               color.equals(coche.color);
    }

    @Override
    public int hashCode() {
        int result = marca.hashCode();
        result = 31 * result + modelo.hashCode();
        result = 31 * result + color.hashCode();
        result = 31 * result + year;
        return result;
    }
}
