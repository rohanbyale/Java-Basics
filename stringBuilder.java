public class stringBuilder {
    public static void main(String[] args) {
StringBuilder sb = new StringBuilder("Rohan");
   System.out.println(sb);    
//char at imdex 0
System.out.println(sb.charAt(0));
// set char at index
sb.setCharAt(0,'t' );
System.out.println(sb);
// insert
sb.insert(0, 's');
System.out.println(sb);

        // delete the char
        sb.delete(0, 1);
        System.out.println(sb);
        // append 
        sb.append("b");
        sb.append("y");
        sb.append("a");
        sb.append("l");
        sb.append("e");
        System.out.println(sb.length());
        // reverse string
        


    }
}
