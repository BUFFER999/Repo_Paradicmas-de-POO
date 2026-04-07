package com.poo.abstraccion;

public class Circulo extends Figura {
    private double radio;

    // El constructor solo necesita el nombre y el radio
    public Circulo(String nombre, double radio) {
        super(nombre); // Pasa el nombre a la clase Figura
        this.radio = radio;
    }

    // Método para calcular el área del círculo
    @Override 
    public double calcularArea() {

        return Math.PI * Math.pow(radio, 2); 
    }
}