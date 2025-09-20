package org.example;

public class Gato  extends Animal {
    public Gato(String nombre){
        super(nombre);
    }
    public Gato(String nombre, int edad){
        super(nombre, edad);
    }
    @Override
    public String hablar(){
        System.out.println(super.hablar());
        return "El gato dice miau";
    }
}
