package Recursion;

public class sumOfFib {
    public static void main(String[] args) {
        int n=5;
        System.out.println(calcFib(n));
    }

    public static int calcFib(int n){
        if (n ==0) return 0;
        if (n ==1) return 1;

        return calcFib(n-1) + calcFib(n-2);

    }
}
