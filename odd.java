import java.util.Scanner;

import javax.swing.plaf.synth.SynthCheckBoxMenuItemUI;

public class odd {
    public static void printSumOfOddNumbers( int n){
        int sum = 0;
        for(int i=1;i<=n;i+=2){
            sum+=i;

        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printSumOfOddNumbers(n);
        
    }
    
}
