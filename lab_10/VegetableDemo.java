/*The abstract vegetable class has three subclasses named Potato, Brinjal and Tomato.
Write a java program that demonstrates how to establish this class hierarchy. Declare
one instance variable of type String that indicates the color of a vegetable. Create and
display instances of these objects. Override the toString() method of object to return a
string with the name of vegetable and its color. */

import java.util.*;

abstract class Vegetable {

    String color;

    Vegetable(String color) {
        this.color = color;
    }

    public String toString() {
        return "Vegetable: " + this.getClass().getSimpleName() + ", Color: " + this.color;
    }
}

class Potato extends Vegetable {
    Potato(String color) {
        super(color);
    }
}

class Brinjal extends Vegetable {
    Brinjal(String color) {
        super(color);
    }
}

class Tomato extends Vegetable {
    Tomato(String color) {
        super(color);
    }
}

public class VegetableDemo {

    public static void main(String[] args) {
        Potato potato = new Potato("Brown");
        Brinjal brinjal = new Brinjal("Purple");
        Tomato tomato = new Tomato("Red");

        System.out.println(potato);
        System.out.println(brinjal);
        System.out.println(tomato);
    }
}