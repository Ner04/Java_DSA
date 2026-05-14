package OOPS.Inheritance;

public class car extends vehicle{
    

    void print(){
        // super.print();
        scooter s = new scooter();
        s.breaking(this);
        System.out.println(this);
        // System.out.println("This is a car is really nice by the child ");
    }
    public static void main(String[] args) {
        car c = new car();
        c.print();
    }
}


class scooter {

    void breaking ( car c){
            System.out.println("Breaking the car");
    }
}
 