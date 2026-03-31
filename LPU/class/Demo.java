import java.text.ListFormat.Style;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

interface Data {
    double square(int a);
}
//utility
class Math{
    private Math(){

    }
    static int sum(int... arr){
        int sum = 0;
        for(int a: arr){
            sum += a;
        }
        return sum;
    }
}


class Demo{
    public static void main(String args[]){
        // Data d1 = a -> a*a;
        // double ans = d1.square(12);
        // System.out.println(ans);

        // System.out.println(Math.sum(1,2,3,4));
        // Date date = new Date();
        // System.out.println(date);

        // Calendar today = Calendar.getInstance();
        // System.out.println(today.getTime());

        // today.add(Calendar.DATE,2);
        // System.out.println(today.getTime());

        LocalDate today= LocalDate.now();
        System.out.println(today);

        // LocalDateTime todayTime = LocalDateTime.now();
        // System.out.println(todayTime);

        LocalDate newDate = today.plusDays(2);
        System.out.println(newDate);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formatedDate = today.format(formatter);
        System.out.println(formatedDate);
            
    }
}
