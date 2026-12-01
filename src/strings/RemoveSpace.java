package strings;
import java.util.*;
public class RemoveSpace {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        String b = "";
        for(int i = 0; i < a.length(); i++){
            if(a.charAt(i) != ' '){
                b = b + a.charAt(i);
            }
        }
        System.out.println(b);
    }
}
