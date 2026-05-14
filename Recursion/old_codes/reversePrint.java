package Recursion;

public class reversePrint {
    public static void main(String[] args) {
        reversePrint(5);
    }


    public static void reversePrint(int n){
        if (n==0){
            return;
        }
        System.out.println(n);
        reversePrint(n-1);
    }
}
