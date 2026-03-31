import java.util.*;

public class Functions {
    public static void printMyName(String name){
        System.out.println(name);
        return;
    }

    public static int printSum(int a,int b){
        int sum = a+b;
        return sum;
    }

    public static int printProduct(int a,int b){
        int product = a*b;
        return product;
    }

    public static int printFactorial(int num){
        int fact = 1;
        for(int i=1;i<=num;i++){
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        printMyName(name);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = printSum(a, b);
        System.out.println("Sum of "+ a + " + " + b + " = " + sum);

        int product = printProduct(a, b);
        System.out.println("Product of "+a +" * " + b + " = " + product );
        
        int num = sc.nextInt();
        int fact = printFactorial(num);
        System.out.println("fact = "+fact);

    }
}
