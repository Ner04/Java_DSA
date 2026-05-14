package OOPS.Inheritance;

public class vehicle {
    
    int wheelsCount;
    int maxSpeed;

    public vehicle(){
        this.wheelsCount = 4;
        this.maxSpeed = 200;
    }

    void print(){
        System.out.println("Wheels: "+wheelsCount);
        System.out.println("Max Speed: "+maxSpeed);
        System.out.println("This is a vehicle is really nice ");
    }
}
