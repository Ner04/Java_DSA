public class binaryPalindrom {
    public static boolean isBinaryPalindrome(int num) {
        String binaryStr = Integer.toBinaryString(num); // Convert to binary
        int n = binaryStr.length();
        
        for (int i = 0; i < n / 2; i++) { // Iterate only till the middle
            if (binaryStr.charAt(i) != binaryStr.charAt(n - 1 - i)) {
                return false; // If mismatch found, not a palindrome
            }
        }
        return true; // If all matched, it's a palindrome
    }

    public static void main(String[] args) {
        System.out.println(isBinaryPalindrome(9));  // true (1001)
        System.out.println(isBinaryPalindrome(5));  // true (101)
        System.out.println(isBinaryPalindrome(10)); // false (1010)
        System.out.println(isBinaryPalindrome(15)); // true (1111)
    }
}
