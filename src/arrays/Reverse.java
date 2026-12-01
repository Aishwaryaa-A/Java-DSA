package arrays;
import java.util.*;
public class Reverse {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        int[] a = new int[n];
        System.out.print("Enter the elements: ");
        for(int i = 0 ; i < n ; i++){
            a[i] = s.nextInt();
        }
        System.out.print("Reverse: ");
        for(int i = n-1 ; i >= 0 ; i--){
            System.out.print(a[i]+" ");
        }

    }
}
