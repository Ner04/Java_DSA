package OOPS.ObjectClass;


public class ObjectClass {

    static class tech {
        String model;
        int year;

        //this is the constructor - this is used to define variables for this
        public tech(String model , int year){
            this.model= model;
            this.year= year;
        }
    }
    public static void main(String[] args) {
       tech obj = new tech("tech" , 2022);
        System.out.println(obj.toString());;
        System.out.println(obj.getClass());
    }
}
