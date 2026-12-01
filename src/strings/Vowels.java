package strings;
import java.util.*;
public class Vowels {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        int vowels = 0;
        int consonents = 0;
        int length = a.length();
        for(int i = 0; i < length; i++){
            if(a.charAt(i) == 'a' || a.charAt(i) == 'e' || a.charAt(i) == 'o' || a.charAt(i) == 'u'|| a.charAt(i) == 'A' || a.charAt(i) == 'E' || a.charAt(i) == 'O' || a.charAt(i) == 'U'|| a.charAt(i) == 'i' || a.charAt(i) == 'I'){
                vowels++;
            }
            else if(a.charAt(i) >= 'a' && a.charAt(i) <= 'z' || a.charAt(i) >= 'A' && a.charAt(i) <= 'Z'){
               consonents++;
            }
        }
        System.out.println("Vowels: "+vowels);
        System.out.println("Consonents: "+consonents);
    }
}
