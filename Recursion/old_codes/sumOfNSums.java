package Recursion;
import java.lang.Math;
public class sumOfNSums {
    public static void main(String[] args) {
        System.out.println(sumOfN( 15));
    }

    public static int sumOfN(int n){
        if(n==0){
            return 0;
        }
        return n + sumOfN(n-1);
    }

}
