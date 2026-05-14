package Recursion;

import java.util.Scanner;
// time complexity
public class multX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();
        System.out.println(max(n,x));

    }

    public static int max(int n , int x){
         if ( x==0) return 1;
         return n * max(n,x-1);
    }
}
