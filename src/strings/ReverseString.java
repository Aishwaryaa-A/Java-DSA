package strings;
import java.util.*;
public class ReverseString {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        int length = a.length();
        for(int i = length - 1 ; i >= 0 ; i--){
            System.out.print(a.charAt(i));
        }
    }
}
