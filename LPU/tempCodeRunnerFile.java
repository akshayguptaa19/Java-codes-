import java.util.*;
public class input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a+b;

        System.err.println("Sum = "+" " + sum);

        int age = sc.nextInt();
        if(age > 18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Not Adult");
        }
    }
}
