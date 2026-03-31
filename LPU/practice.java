import java.util.Scanner;

// public class practice {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = 0;
//         int temp = n;
//         while(temp != 0){
//             int digit = temp % 10;
//             sum += digit;
//             temp = temp / 10;
//         }

//         int tempo = n;
//         int reverse = 0;
//         while(tempo != 0){
//             int digit = tempo % 10;
//             reverse = digit + reverse*10;
//             tempo = tempo / 10;
//         }


//         System.out.println(reverse);
//         System.out.println(sum);
//         sc.close();
//     }
// }


// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             for(int j=0;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for(int i=1;i<=n;i++){
//             for(int j=i;j<=n;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// complete Pyramid
//     *
//    * *
//  * * * * 
// * * * * *

// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

        // int n = sc.nextInt();

        // for(int i=1;i<=n;i++){
        //     //space 
        //     for(int j=n-1;j>=i;j--){
        //         System.out.print(" ");
        //     }
            
        //     for(int j=1;j<=i;j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
//     }
// }


// invert
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

        // for(int i=n;i>=1;i--){
        //     //space 
        //     for(int j=i;j<n;j++){
        //         System.out.print(" ");
        //     }

        //     for(int j=i;j>=1;j--){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
//     }
// }

// diamond

// public class practice{
//     public static void main(String[]  args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         //complete pyramid
//         for(int i=1;i<=n;i++){
//             //space 
//             for(int j=n-1;j>=i;j--){
//                 System.out.print(" ");
//             }
            
//             for(int j=1;j<=i;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//         //invert Complete pyramid
//         for(int i=n;i>=1;i--){
//             //space 
//             for(int j=i;j<n;j++){
//                 System.out.print(" ");
//             }

//             for(int j=i;j>=1;j--){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//     }
// }


//butterfly
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         //half pyramid
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
            
//             //space upar wala
//             for(int j=(2*n - 2*i);j>=1;j--){
//                 System.out.print(" ");
//             }
            
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//         for(int i=n;i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
            
//             //space upar wala
//             for(int j=(2*n - 2*i);j>=1;j--){
//                 System.out.print(" ");
//             }
            
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }


//     }
// }

//square like that 

// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
        
//         int n = sc.nextInt();

//         for(int i=1;i<=n;i++){
            
//             for(int j=1;j<=n;j++){
//                 if(j == 1 || i == 1 || i == n || j== n){
//                     System.out.print("*");
//                 }
//                 else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

//
// 1
// 22
// 333
// 4444
// 55555

// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(i);
//             }
//             System.out.println();
//         }
//     }
// }


//1
//12
//123
//1234
//12345

// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }


// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int sum = 0;
//         int temp = n;

//         do{
//             int digit = temp % 10;
//             sum += digit;
//             temp = temp / 10;
//         }while(temp != 0);

//         System.out.println(sum);
//     }
// }


public class practice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j] > arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}