package arrays;
import java.util.*;
public class Average {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        System.out.print("Enter the elements: ");
        int[] a = new int[n];
        int sum = 0;
        for(int i = 0; i < n ; i++){
            a[i] = s.nextInt();
            sum = sum + a[i];
        }
        float average = (float) sum / n;
        System.out.println("average = "+average);
    }
}
