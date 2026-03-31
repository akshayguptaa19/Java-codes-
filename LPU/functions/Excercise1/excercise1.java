// import java.util.*;

// Q1
// public class excercise1 {

//     public static int avgerage(int a,int b,int c){
//         int avg = (a+b+c)/3;
//         return avg;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc. nextInt();
//         int c = sc.nextInt();

//         System.out.println("AVg = "+ avgerage(a, b, c));
//     }
// }


// Q2
// public class excercise1 {
//     public static int sumOdd(int n){
//         int sum = 0;
//         for(int i=1;i<=n;i++){
//             if(i % 2 != 0){
//                 sum += i;
//             }
//         }
//         return sum;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         System.out.println("Sum of Odd = "+ sumOdd(n));
//     }
// }


// Q3
// public class excercise1 {
//     public static int greater(int a,int b){
//         return Math.max(a,b);
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         System.out.println("greatest is " + greater(a, b) );
//     }
// }


// Q9 GCD
// public class excercise1{
//     public static int gcd(int a,int b){
//         while(b != 0){
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         return a;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int a  = sc.nextInt();
//         int b = sc.nextInt();

//         System.out.println("GCD = "+gcd(a, b));
//     }
// }


