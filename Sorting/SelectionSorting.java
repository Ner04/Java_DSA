package Sorting;
import java.util.Scanner;

public class SelectionSorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking array size from user
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        // Declaring the array
        int[] arr = new int[size];

        // Taking array elements from user
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Calling selection sort
        selectionSort(arr);

        // Printing sorted array
        System.out.println("Sorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }

    // Selection Sort implementation
    public static void selectionSort(int[] arr) {
        for (int i = 0; i <=arr.length - 2; i++) {
            int min = i;
            for (int j = i + 1; j <=arr.length-1; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            // Swap if needed
            
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            
        }
    }
}
