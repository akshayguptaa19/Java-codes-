import java.util.*;
public class TwoSum {
    public static void main(String[] args){
        int[] arr = {2,3,9,1,5};

        int target = 7;
        int n  = arr.length;

        Arrays.sort(arr);

        int i=0,j=arr.length - 1;
        while(i < j){
            if(arr[i] + arr[j] == target)
                System.out.print("found");
            if(arr[i] + arr[j] > target){
                j--;
            }
            else{
                i++;
            }
        }


    }
}
