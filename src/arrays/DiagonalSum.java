package arrays;
import java.util.*;
public class DiagonalSum {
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
        int primary = 0;
        int secondary = 0;
        for(int i = 0; i < n ; i++){
            for(int j = 0; j < m ; j++){
                if( i == j ){
                    primary = primary + a[i][j];
                }
                if( (i+j) == n-1){
                    secondary = secondary + a[i][j];
                }
            }

        }
        System.out.println("Sum of primary diagonal: "+primary);
        System.out.println("Sum of secondary diagonal: "+secondary);

    }
}
