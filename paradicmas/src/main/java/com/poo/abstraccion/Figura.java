package com.poo.abstraccion;

public abstract class Figura {

    
    protected String nombre;

    //constructor
    public Figura (String nombre) {
        this.nombre = nombre;

    }

    //metodo get para el nombre de la figura
    public String getNombre() {
        return nombre;

    }

    //metodo de abstracción de la figura
    public abstract double calcularArea();
}
