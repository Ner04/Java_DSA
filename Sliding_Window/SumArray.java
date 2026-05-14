package Sliding_Window;

public class SumArray {

    public static void main(String[] args) {

        int arr[] = {2, 5, 1, 7, 10};
        int k = 14;

        System.out.print(sumOfSubKnArray(arr, k));
    }

    public static int sumOfSubKnArray(int arr[], int k) {

        int len = arr.length;
        int maxlen = 0;

        for (int i = 0; i < len; i++) {

            int sum = 0;

            for (int j = i; j < len; j++) {

                sum = sum + arr[j];

                if (sum <= k) {
                    maxlen = Math.max(maxlen, (j - i + 1));
                }
            }
        }

        return maxlen;
    }
}