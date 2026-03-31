import java.util.*;
public class input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // int sum = a+b;
        
        // System.out.println("Sum = "+" " + sum);

        
        // int age = sc.nextInt();
        // if(age > 18){
        //     System.out.println("Adult");
        // }
        // else{
        //     System.out.println("Not Adult");
        // }
        
        // String s = sc.nextLine();
        // sc.close();
        // System.out.println(s); 
        // int max;

        // if(a > b){
        //     System.out.println(a+" " +"is greater than " + b);
        //     max = a;
        // }
        // else if(a < b){
        //     System.out.println(b + " "+ "is greater than " + a);
        //     max = b;
        // }
        // else{
        //     System.out.println("Both equal ");
        //     max = a;
        // }

        // if(max % 2 == 0){
        //     System.out.println("EVen");
        // }
        // else{
        //     System.out.println("Odd");
        // }

        
        // get
        // int n = sc.nextInt();
        // int pos = sc.nextInt();

        // int BM = 1 << pos;

        // if((n & BM) == 0){
        //     System.out.println("bit is set to 0");
        // }
        // else{
        //     System.out.println("bit is set to 1");
        // }


        // // set
        // int newnum = n | BM;
        // System.out.println(Integer.toBinaryString(newnum));
        
        
        //clear
        // int n = sc.nextInt();
        // int pos = sc.nextInt();

        // int BM = 1 << pos;
        // int newBM = ~BM;

        // int newnum = n & newBM;

        // System.out.println(newnum);


        //toggle 1st way
        // int n = sc.nextInt();
        // int pos = sc.nextInt();

        // int BM = 1<<pos;
        // int newnum = n ^ BM;

        // System.out.println(newnum);

        // toggle 2nd way
        int n = sc.nextInt(); // 5  1 0 1  100     100
        int pos = sc.nextInt(); //2

        int BM = 1<<pos; // 100 
        int newNum;

        if((n & BM) == 0){
            //set
            newNum = n | BM;
        }
        else{
            //clear
            newNum = n & (~BM);
        }

        System.out.println(newNum);
    }
}



