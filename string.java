public class string {
    public static void main(String[] args) {
        /*  concatenation
        String firstName = " rohan";
        String lastName = "byale";
        String fullName =  firstName + lastName ;
        System.out.println( fullName.length());

        // charAt
        for( int i =0; i<fullName.length();i++){
            System.out.println(fullName.charAt(i));

        } */

// compare 
String name1 = "Rohan";
String name2 ="Rohn";
 if (name1.compareTo(name2)==0){
    System.out.println(" Strings are equal");

 }else {
    System.out.println(" Strings are not equal");
 }

 // substring
 String sentence = " my name is rohan";
 String name = sentence.substring( 11, sentence.length()) ;
 System.out.println(name);

    }
    
}
