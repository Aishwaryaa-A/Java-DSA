package arrays;
import java.util.*;
public class Largest {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[] a = new int[10];
        System.out.print("Enter the elements: ");
        for(int i = 0; i < 10 ; i++){
            a[i] = s.nextInt();
        }
        int largest = a[0];
        for(int i = 1; i < 10 ; i++){
            if (a[i] > largest){
                largest = a[i];
            }
        }
        System.out.println("Largest element = " + largest);


    }
}
