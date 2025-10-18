package com.ilerna.accesodatos.ejercicios.Ejercicio06_FicherosJSON;

/**
 * Clase Coche con atributos básicos
 * Paso 1: Define la clase Coche con atributos, constructores, getters, setters y toString
 */
public class Coche {
    private String marca;
    private String modelo;
    private String color;
    private int year;

    public Coche() {
    }

    // Constructor con parámetros
    public Coche(String marca, String modelo, String color, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.year = year;
    }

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
}
