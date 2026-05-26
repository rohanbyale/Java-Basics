import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        
        //for(int counter =0; counter<50; counter = counter + 1){
            //System.out.println(" symon go back");
       // }

       // PRINT 0 TO 10 NUMBERS
       
       //for (int i = 0; i<11; i++){
       // System.out.println(i);
      // }

      // WHILE LOOP

     // int i=0;
     // while(i<10){
      //  i++;
      //  System.out.println(i);

//}

  // DO WHILE LOOP
 //  int i =0;
 // do {
     //   System.out.println(i);
      //  i++;
   // }
 //   while (i<11);
 Scanner sc= new Scanner(System.in);
 int n = sc.nextInt();
   int sum = 0;
  for (int  i=0;i<=n;i++){
    sum = sum+i;

  }
  System.out.println(sum);

    }
}
