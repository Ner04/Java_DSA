package numericalProblems;

public class lcmHcd {
    public static void main(String[] args) {
        int div=0 ;
        int n =4;
        for( int i =1; i<=n;i++){
            div += (n / i) * i;
            System.out.println("n/i"+n/i);
            System.out.println("div"+div);
        }
        System.out.println(div);

    }
}
