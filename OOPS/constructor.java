/*
 Constructors
 1. Constructors are invoked implicitly when you instantiate objects
 2. The two rules for creating a constructor are:
    -> the name of the construtor should be same as the class.
    -> A java constructor must not have a return type
 3. If a class doesn't have a constructor, the java compiler automatically creates a default constructor during run-time. The default 
 constructor initializes instance variables with default values.
 4. Default Constructor - a constructor that is automatically created by the java compiler  if it is not expilicitly defined.
 5. A constructor can't be abstract or static or final 
 6. A constructor can be overloaded but can not be overridden.
 
 */



package OOPS;

public class constructor {
    public static void main(String[] args) {
        Complex complex=new Complex(3, 4);
        Complex complex2=new Complex(5, 6);
        complex.print();
        complex2.print();
    }
}

class Complex{
    int a;
    int b;

    public Complex(int real , int imaginary){
        a=real;
        b=imaginary;
    }


    void print(){
        System.out.println(a + " + " +b+"j" );
    }
}
