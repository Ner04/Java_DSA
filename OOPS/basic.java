package OOPS;

public class basic {

    public static void main(String[] args) {
        
        Dog dog = new Dog();
        dog.name="Tommy";
        dog.bark();

        
    }

}

 class Dog{
    String name;
    int age;
    
    void walk(){
        System.out.println(name+"can walk");
    }

    void bark(){
        System.out.println(name+" dog can bark");
    }
}