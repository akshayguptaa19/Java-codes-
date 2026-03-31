import java.util.*;
// public class simple {

//     public static void printMyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.next();
//         printMyName(name);
//     }
// }




// public class simple {
//     public static int calculateSum(int a,int b){
//         int sum = a+b;
//         return sum;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         System.out.println("Sum = " + calculateSum(a, b));
//     }
    
// }

//factorial 

public class simple {
    public static int factorial(int n){
        int fact = 1; 
        for(int i=1;i<=n;i++){
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("fact = "+ factorial(n));
    }

    
}
