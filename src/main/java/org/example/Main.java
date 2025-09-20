package org.example;
public class Main {
    public static void main(String[] args) {
    Animal animal1 = new Animal("Animalito",5 );
        System.out.println(animal1.hablar());
    Animal animal2 = new Perro("Firulais", 5);
        System.out.println(animal2.hablar());

    Animal animal3 = new Gato("Michi", 3);
        System.out.println(animal3.hablar());
    }

}
