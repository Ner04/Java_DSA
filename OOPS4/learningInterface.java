package OOPS4;

public class learningInterface {

    public static void main(String[] args) {
        Monkey m1 = new Monkey();
        m1.sleep();
        m1.walk();
    }
}

    interface Animal {

        void walk();
        void drinks();
    }

    interface Pet{
        void sleep();
        void drinks();
    }

    class Monkey implements Animal,Pet{

        @Override
        public void walk() {
            System.out.println("Monkey is walking");
        }

        @Override
        public void sleep() {
            System.out.println("Monkey is sleeping");
        }
    }



