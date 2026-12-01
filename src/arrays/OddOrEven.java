package arrays;
import java.util.*;
public class OddOrEven {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        int[] a = new int[n];
        System.out.print("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }
        int even = 0;
        int odd = 0;
        for(int i = 0; i < n ; i++){
            if(a[i] % 2 == 0){
                even++;
            }
            else {
                odd++;
            }
        }
        System.out.println("Total even numbers: "+even);
        System.out.println("Total odd numbers: "+odd);
    }
}
