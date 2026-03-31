import java.nio.channels.Pipe.SourceChannel;
import java.util.*;

public class simple {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // int num = sc.nextInt();
        // System.out.println("Num = "+num);

        // sc.nextLine();

        // String name = sc.nextLine();
        // System.out.println("Your name is "+name);

        String sentence = "My name is Tony";
        // substring(beggingIndex , endingIndex)
        String name = sentence.substring(11,sentence.length());

        System.out.println(name);
    }
}
