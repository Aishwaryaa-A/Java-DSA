package strings;
import java.util.*;
public class Palindrome {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        int length = a.length();
        String rev = "";
        for(int i = length - 1 ; i >= 0 ; i--){
           rev = rev + a.charAt(i);
        }
        if (a.equalsIgnoreCase(rev)){
            System.out.println("It is a palindrome");
        }
        else{
            System.out.println("It is not a palindrome");
        }
    }
}
