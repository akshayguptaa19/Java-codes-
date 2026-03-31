import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;

import javax.annotation.processing.Filer;
class MyException extends Exception{
    MyException(String msg){
        super(msg);
    }
}

public class Main {
    public static void main(String[] args){
        // int a = 9;
        // int b = 0;

        // try{
        //     int ans = a/b;
        // }catch(ArithmeticException e){
        //     System.out.println(e.getMessage());
        // }finally{
        //     System.out.println("Always Executed");
        // }
        // System.out.println("Code is running");

        // try{
        //     FileReader reader = new FileReader("text.txt");
        // } catch (FileNotFoundException e){
        //     System.out.println(e.getMessage());
        // }

        try{
            divide(8,1);
        } catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }

    static void divide(int a,int b) throws ArithmeticException{
        if(b == 1){
            throw new ArithmeticException("Exception caught");
        }
    }

    static void openFile() throws FileNotFoundException{
        throw new FileNotFoundException()
        FileReader  reader = new FileReader("text.exe");

    }
}
