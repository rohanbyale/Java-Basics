import java.util.Scanner;

public class vote {
    public static void voteEligible(int age ){
         

        

        if(age  >18 ){
            System.out.println(" Person is eligible for vote ");
        }
        else {
            System.out.println(" Person is not eligible for vote ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the age 4");
        
        int age = sc.nextInt( );
        

        voteEligible( age );
        
    }
    
}
