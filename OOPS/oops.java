package OOPS;

public class oops {
    public static void main(String[] args) {
       Dog d1 = new Dog();
       d1.name = "Tommy";
       d1.age = 3;
       d1.color = "Brown";



       Dog D2 = new Dog();
       D2.name = "Rocky";
       D2.age = 5;      
         D2.color = "Black";        
         D2.walk();
    d1=D2;
      d1.walk();

    
        }

}

class Dog {
    String name;

    int age;
    
    String color;

    void walk(){
        System.out.println(name + " can walk who is of age  " + age  );
    }
}
