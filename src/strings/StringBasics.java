package strings;
import java.util.*;
public class StringBasics {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String name = s.nextLine();
        System.out.println("Length of the string: "+name.length());
        System.out.println("First character of the string: "+name.charAt(0));
        System.out.println("Last character of the string: "+name.charAt(name.length()-1));
        System.out.println("Uppercase of the string: "+name.toUpperCase());
        System.out.println("Lowercase of the string: "+name.toLowerCase());
    }
}
