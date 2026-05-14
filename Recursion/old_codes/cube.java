package Recursion;

import java.util.Scanner;

public class cube {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); 
        scanner.close();  
        System.out.print(sumOfCubes(n));
    }


    public static int sumOfCubes(int n){
        if(n==0){
            return 0;
        }
        return (int) Math.pow(n,3) + sumOfCubes(n-1);
    }
}
