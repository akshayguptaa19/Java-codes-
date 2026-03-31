import java.util.*;

public class stringBuider {
    public static void main(String[]  args){
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        //char at index 0 
        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0,'A');
        System.out.println(sb);

        //insert char at index 0
        sb.insert(0, 'S');
        System.out.println(sb);

        //delete char at index or (subString)
        //end index include nahi hoti hai
        sb.delete(2,4);
        System.out.println(sb);

        //append (last me add karna )
        sb.append("h");
        sb.append("e");
        sb.append("l");
        sb.append("l");
        sb.append("o");

        System.out.println(sb);                        
    }
}
