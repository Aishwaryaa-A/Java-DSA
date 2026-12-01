package loops;
import java.util.*;
public class Palindrome {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number to check: ");
        int a = s.nextInt();
        int original = a;
        int reverse = 0;
        while( a != 0){
            int digit = a % 10 ;
            reverse = reverse * 10 + digit;
            a = a / 10;
        }
        if ( original == reverse){
            System.out.print(original +" is a palindrome");
        }
        else{
            System.out.print("It is not a palindrome");
        }

    }
}
