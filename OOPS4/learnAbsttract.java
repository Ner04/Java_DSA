package OOPS4;

public class learnAbsttract {
    public static void main(String[] args) {
     Car c1 = new Car();
     c1.accelerate();
     c1.brakes(4);
    }
}


abstract class Vehicle {
    abstract void accelerate();
    abstract int brakes ( int wheels);

}


 class Car extends Vehicle{

     void accelerate() {

     }

     int brakes(int wheels) {
         return 0;
     }
 }


 class Scooter extends Vehicle{

     @Override
     void accelerate() {

     }
     int brakes(int wheels) {
         return 0;
     }
 }