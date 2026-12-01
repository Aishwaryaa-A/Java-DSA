package arrays;
import java.util.*;
public class Smallest {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        int[] a = new int[n];
        System.out.print("Enter the elements: ");
        for(int i = 0 ; i < n ; i++){
            a[i] = s.nextInt();
        }
        int smallest = a[0];
        for(int i = 1 ; i < n ; i++ ){
            if(a[i] < smallest){
                smallest = a[i];
            }
        }
        System.out.print("Smallest element = "+smallest);
    }
}
