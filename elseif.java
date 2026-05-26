import java.util.*;
public class elseif {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();

      //  if (button ==1){
       //     System.out.println(" hello");
      //  }
      //  else if (button == 2) { 
         //   System.out.println(" namaste");

        //}
       // else {
          //  System.out.println(" how are  you");
      //  }
      
      switch (button) {
        case 1: System.out.println(" hello");
        break;
        case 2: System.out.println(" namaste");
        break;
        
        case 3 : System.out.println(" how are you");
      break;

        default: System.out.println(" simon go back");
            break;
      }
    }
}