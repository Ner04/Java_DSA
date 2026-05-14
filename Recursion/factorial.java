package Recursion;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        System.out.println(calcFactorial(5));
    }

    public static int calcFactorial(int n ){
        if ( n ==0){
            return 1;
        }
        return n*calcFactorial(n-1);

    }


}
