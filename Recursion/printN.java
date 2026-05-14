package Recursion;

public class printN {
    public static void main(String[] args) {
        printNumb(10);
    }

    public static void printNumb(int n) {
        if (n == 0) {
            return;
        }

        System.out.println(n); // print first
        printNumb(n - 1);
    }
}

// isme kyaa hua the function call ke time par n-1 pass ho rha hai aur jab n=0 ho jata hai to return ho jata hai aur uske baad print statement execute hota hai.