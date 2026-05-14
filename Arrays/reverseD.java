public class reverseD {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k =2;
        reverse(arr,k);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void reverse(int[] arr,int  k){
       int d = arr.length%k;
       int [] temp = new int[d];
       for(int i=0;i<d;i++){
           temp[i] = arr[i];
       }

       for(int i=d;i<arr.length;i++){
           arr[i-d] = arr[i];
       }
       for(int i=0;i<d;i++){
           arr[arr.length-d+i] = temp[i];
       }
    }
}
