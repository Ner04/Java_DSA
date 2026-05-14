package Recursion;

public class fib {
    public static void main(String[] args) {
        int n = 5;
        int a =0;
        int b =1;
        System.out.println(a);
        System.out.println(b);
        fibSeriesPrint(a, b , n-2);
    }


    public static int fibSeriesPrint(int a , int b , int n) {
        if (n==0) return 0;
        int c = a+b;
        System.out.println(c);
        fibSeriesPrint(b,c, n-1);
        return c;
    }
} 