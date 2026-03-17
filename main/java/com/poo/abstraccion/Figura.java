package com.poo.abstraccion;

public class Figura {

    protected String nombre;
    
    //constructor
    
    public Figura(String nombre) {
        this.nombre = nombre;
    }

    //metodo get para el nombre de la figura
    public String getNombre() {
        return nombre;
    }
    
    //metodo abstracto para calcular el area de la figura
    public abstract double calcularArea();

    //metodo abstracto para mostrar la informacion de la figura
    public abstract void mostrarInformacion(){
        System.out.println("nombre de la figura: " + nombre );
        System.err.println("area de la figura: " + calcularArea() );
    }
}
