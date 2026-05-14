public class arraySorted {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int len = arr.length;
        System.out.println(isSorted(arr,len));
    }

    public static boolean isSorted(int[] arr , int num){
         if (num== 1){
             return true;
         }
          while(num>1){
              if(arr[num-1] < arr[num-2]){
                  return false;
              }
              num--;
            }
            return true;
    }
}
