/*
 Method overloading 
 1. Two or more methods can have the same name inside the same class if they accept different arguments. This feature is known as method 
 overleading .
 2. Method overlading is achieved by either: 
   -> Changing the number of arguements
   -> Changing the data type of arguement
   -> other all methods won't work in this

 3. It is not method overloading if we have only change the rerturn type of methods . there must be differences in the number of parameters  
 */



package OOPS;

public class methodOverloading {
    public static void main(String[] args) {
        Greet greet = new Greet();
        greet.greetings();
        greet.greetings("Shubham");
        greet.greetings(8);
        greet.greetings("Shubham",5);
    }
}
class Greet{
    void greetings(){
        System.out.println("Good Morning !!");
    }
    void greetings(String name){
        System.out.println("Good morning "+name);
    }

    void greetings(int num){
        System.out.println("Good morning "+num);
    }


    void greetings(String name , int count){
        for (int i =0;i<count;i++){
            System.out.println("Good morning "+ name);
        }
    }

    
}
