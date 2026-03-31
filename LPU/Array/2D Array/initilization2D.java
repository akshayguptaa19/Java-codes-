import java.util.*;

public class initilization2D {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] arr = new int[row][col];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        // for(int i=0;i<row;i++){
        //     for(int j=0;j<col;j++){
        //         System.out.print(arr[j][i]+" ");
        //     }
        //     System.out.println();
        // }  
        
        
        //row wise sum;

        // for(int i=0;i<row;i++){
        //     int sum = 0;
        //     for(int j=0;j<col;j++){
        //         sum += arr[i][j];
        //     }
        //     System.out.println("Row "+ (i+1)+" " +"Sum = "+sum);
        // }

        //col wise sum 
        // for(int i=0;i<row;i++){
        //     int sum = 0;
        //     for(int j=0;j<col;j++){
        //         sum += arr[j][i];
        //     }
        //     System.out.println("Sum of col "+(i+1)+" "+ sum);

        // }

        // 1 2 3
        // 4 5 6
        // 7 8 9

        // ans 
        // 1 2 3
        // 6 5 4
        // 7 8 9

        // for(int i=0;i<row;i++){
        //     if(i % 2 == 0){
        //         for(int j=0;j<col;j++){
        //             System.out.print(arr[i][j]+" ");
        //         }
        //     }
        //     else{
        //         for(int j=col-1;j>=0;j--){
        //             System.out.print(arr[i][j]+" ");
        //         }
        //     }
        //     System.err.println();
        // }

        // 1 2 3
        // 4 5 6
        // 7 8 9

        // for(int i=0;i<row;i++){
        //     for(int j=0;j<col;j++){
        //         if(i == j){
        //             System.out.print(arr[i][j]+" ");
        //         }
        //     }
        //     System.err.println();
        // }

        // for(int i=0;i<row;i++){
        //     System.out.print(arr[i][i]+" ");
        // }
        // System.err.println();

        // for(int i=0;i<row;i++){
        //     System.out.print(arr[i][col-i-1]+" ");
        // }


        

    }


}
