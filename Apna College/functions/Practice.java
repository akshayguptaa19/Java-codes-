import java.util.*;

public class Practice{

    // public static int calculateAvg(int a,int b,int c){
    //     int avg = (a+b+c)/3;
    //     return avg;
    // }

    // public static int oddSum(int n){
    //     int sum = 0;
    //     for(int i=1;i<=n;i++){
    //         if(i%2 != 0){
    //             sum += i;
    //         }
    //     }
    //     return sum;
    // }

    // public static int maxNum(int a,int b){
    //     if(a > b){
    //         return a;
    //     }
    //     else{
    //         return b;
    //     }
    // }

    // public static double circumference(double r){
    //     return 2*3.14*r;
    // }

    // public static int GCD(int a,int b){
    //     while(b !=0){
    //         int temp = b;
    //         b = a%b;
    //         a = temp;
    //     }
    //     return a;
    // }

    public static void Fibonacci(int n){
        int a = 0;
        int b = 1;

        if(n >= 1)System.out.print(a+" ");
        if(n >=2)System.out.print(b+" ");

        for(int i=3;i<=n;i++){
            int c = a+b;
            System.out.print(c+" ");
            a = b;
            b = c;
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();

        // int avg = calculateAvg(a, b, c);
        // System.out.println("Avg = "+avg);

        // int n = sc.nextInt();
        // int OddSum = oddSum(n);
        // System.out.println("Sum of ODD = "+OddSum);

        // int maximum = maxNum(a, b);
        // System.out.println("maximum of "+ a + " & " + b + " is " +maximum);

        // double r = sc.nextDouble();
        // double circle = circumference(r);
        // System.out.println("Circumference = "+circle);

        
        // int a  = sc.nextInt();
        // int b = sc.nextInt();

        // int Gcd = GCD(a, b);
        // System.out.println("GCd of "+a+"&"+b + " = " +Gcd);

        int n = sc.nextInt();
        Fibonacci(n);


    }
}