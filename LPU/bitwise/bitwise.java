import java.util.*;
public class bitwise {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Bitwise AND
        int andResult = a & b;
        System.out.println("Bitwise AND: " + andResult);

        // Bitwise OR
        int orResult = a | b;
        System.out.println("Bitwise OR: " + orResult);

        // Bitwise XOR
        int xorResult = a ^ b;
        System.out.println("Bitwise XOR: " + xorResult);

        // Bitwise NOT
        int notA = ~a;
        int notB = ~b;
        System.out.println("Bitwise NOT of a: " + notA)   ;
        System.out.println("Bitwise NOT of b: " + notB);

        //left shift
        int leftShiftA = a << 1;
        int leftShiftB = b << 1;
        System.out.println("Left Shift a: " + leftShiftA);
        System.out.println("Left Shift b: " + leftShiftB);

        //right shift   
        int rightShiftA = a >> 1;
        int rightShiftB = b >> 1;
        System.out.println("Right Shift a: " + rightShiftA);
        System.out.println("Right Shift b: " + rightShiftB);

        
        
        sc.close();
    }
}