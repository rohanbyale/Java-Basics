import java.util.Scanner;

public class greater {
    public static void greaterOfTwo(int a , int b){
        if (a ==  b) {
            System.out.println(" bothe are equal");

        }
        else if ( a >b ){
            System.out.println(" a is greater than b ");
        }
        else {
            System.out.println(" a is smaller ");
        }

        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b = sc.nextInt();

        greaterOfTwo(a, b);
    
        
    }
    
}
