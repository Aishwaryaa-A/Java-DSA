package arrays;
import java.util.*;
public class RowSum {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int n = s.nextInt();
        System.out.print("Enter the column: ");
        int m = s.nextInt();
        int[][] a = new int[n][m];
        System.out.println("Enter the elements of matrix: ");
        for(int i = 0; i < n; i++){
            for(int j = 0 ; j < m ; j++){
                a[i][j] = s.nextInt();
            }
        }
        int sum = 0;
        for(int i = 0; i < n ; i++){
            for(int j = 0; j < m ; j++){
                sum = sum + a[i][j];
            }
            System.out.println("Sum of row "+(i+1)+" :"+sum);
            sum = 0 ;
        }
    }
}
