import java.util.Scanner;

import javax.swing.SingleSelectionModel;

public class array {
    public static void main(String[] args) {
        //int size[]= { 97,98,99,} ;

     /// int marks[]= new int[3];
             //   marks [0]= 97;
           //  marks [1]=98;
               // marks[2]=99;
            // System.out.println(marks[0]);
            Scanner sc = new Scanner(System.in);
            int size = sc.nextInt();
            int numbers []= new int [size];



        for(int i=0;i<size;i++){
            System.out.println(numbers[i]);
        }

    }

    
}