package numericalProblems;

public class secondLargestNumber {
    public static void main(String[] args) {
      int arr[] = {8, 4, 3, 5, 6, 9, 2};
      int n = arr.length;

      int largest= arr[0];
      int secondLargest = -1;


      for(int i =0;i<n;i++){
        if (arr[i] > largest ){
            secondLargest = largest;
            largest = arr[i];
      }
      else if(arr[i]<largest && arr[i]>secondLargest){
            secondLargest = arr[i];
        }  
    }
    System.out.println("Second largest number in the array is: "+secondLargest);
    }




    //     int arr[] = {8, 4, 3, 5, 6, 7, 2};
    //     int n = arr.length;
    //     //largest number in the array
    //     int max = arr[0];
    //     for(int i = 0; i<n; i++){
    //         if(arr[i] > max){
    //             max = arr[i];
    //         }
    //     }
    //    //Second largest number in the array
    //     int secondMax = -1;
    //     for(int i = 0; i<n; i++){
    //          if(arr[i]>secondMax && arr[i]!=max){
    //              secondMax = arr[i];
    //          }
    //     }

    //     System.out.println("Second largest number in the array is: "+secondMax);

    }

