package Recursion;

public class TowerOfHanoi {
    public static void main(String[] args) {
        int n = 3;
        toh(n, "A", "B", "C");
    }

    public static void toh(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + src + " to " + dest);
            return;
        }

        // Step 1: move n-1 from src → helper
        toh(n - 1, src, dest, helper);
 
        // Step 2: move nth disk
        System.out.println("Move disk " + n + " from " + src + " to " + dest);

        // Step 3: move n-1 from helper → dest
        toh(n - 1, helper, src, dest);
    }
}
