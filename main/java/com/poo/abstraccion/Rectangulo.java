package com.poo.abstraccion;

public class Rectangulo extends Figura {

    //atributos para la base y altura del rectangulo
    private double base;
    private double altura;

    //constructor
    public Rectangulo(String nombre, double base, double altura) {
        super(nombre); //llamamos al constructor de la clase padre
        this.base = base;
        this.altura = altura;
    }

    //metodo para calcular el area del rectangulo
    @Override //indica que este metodo es una implementacion del metodo abstracto de la clase padre (figura)
    public double calcularArea() {
        return base * altura; // area = base * altura
    
}

}
