package Sorting;

public class searchSortStaticEntry {
    public static void main(String[] args) {
        int arr[] = { 4 , 1 ,3, 9, 7};
        int n = arr.length;
        for(int i = 0; i <=n-2; i++){
            int min =i;
            for(int j = i; j<=n-1; j++){
                if(arr[j] <arr[min]){
                    min =j;
                }               
            }
            int temp = arr[min];
                arr[min] = arr[i];
                arr[i] = temp; 

        }

        for(int i = 0; i<n; i++){
            System.out.print(arr[i]+"  ");
        }
    }
}
