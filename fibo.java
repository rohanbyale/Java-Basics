import java.util.Scanner;

public class fibo {
    public static void sumOfFibonacci( int n ){
        int a = 0 , b=1;
        System.out.println(n);
        for( int i = 1;i<=n;i++){
            System.out.println(a);
            int next =a+b;
            b=next;

        }

        
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the series ");
        int n = sc.nextInt();
        sumOfFibonacci(n);
        

    }
}
