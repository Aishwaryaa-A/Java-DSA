package arrays;
import java.util.*;
public class SecondLargest {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");

        int n = s.nextInt();

        System.out.print("Enter the number of elements: ");

        int[] a = new int[n];

        for(int i = 0; i < n ; i++){
            a[i] = s.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(a[i] > largest){
                second = largest;
                largest = a[i];
            }
            else if (a[i] > second && a[i] != largest){
                second = a[i];
            }
        }
        if(second == Integer.MIN_VALUE){
            System.out.println("No second largest element");
        }
        else{
            System.out.println("Second largest = "+second);
        }

    }
}
