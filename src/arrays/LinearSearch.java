package arrays;
import java.util.*;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        int[] a = new int[n];
        System.out.print("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }
        System.out.println("Enter the element to search: ");
        int search = s.nextInt();
        for (int i = 0; i < n; i++) {
            if (a[i] == search) {
                System.out.print("Element is found at " + i);
                return;
            }
        }
        System.out.println("Element not found");

    }
}
