package OOPS;

public class basic {

    public static void main(String[] args) {
        
        Dog dog = new Dog("Tommy", 3);
        dog.bark();

        Complex complex = new Complex(5, 6);
        complex.print();
    }
}

class Dog {
    String name;
    int age;
    
    // Constructor
    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void walk() {
        System.out.println(name + " can walk");
    }

    void bark() {
        System.out.println(name + " dog can bark");
    }
}

class Complex {
    int a;
    int b;

    // Constructor
    public Complex(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void print() {
        System.out.println(a + " + " + b + "i");
    }
}
