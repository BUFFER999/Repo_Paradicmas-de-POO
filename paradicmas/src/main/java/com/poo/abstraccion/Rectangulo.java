package com.poo.abstraccion;

public class Rectangulo extends Figura {
    private double base;
    private double altura;

    //constructor
    public Rectangulo (String nombre, double base, double altura) {
        super (nombre); //llama al constructor de la clase padre (figura)
        this.base = base;
        this.altura = altura;
    }

    //metodo para calcular el area del rectangulo
    @Override // indica que este método es un implementación de metodo abstractooub
    public double calcularArea () {
        return base * altura; // area = base * Altura
    
    }


}

