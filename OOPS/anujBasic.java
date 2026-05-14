package OOPS;
public class anujBasic {
    public static void main(String[] args) {
        
        greet();
        System.out.println(add(4, 5));
        avg(5, 5);
    }


    static void greet() {
        System.out.println("Hello Everyone!");
    }

    static int add (int a , int b ){
        int add = a+b;
        return add;
    }

    static void avg ( int a , int b){
        int avg = (a+b)/2;
        System.out.println(avg);

    }
}
