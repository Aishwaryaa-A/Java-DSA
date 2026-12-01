package strings;
import java.util.*;
public class CharacterFrequency {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        System.out.println("Enter the character: ");
        char c = s.next().charAt(0);
        int count = 0;
        for(int i = 0; i < a.length() ; i++){
            if(a.charAt(i) == c){
                count++;
            }
        }
        System.out.println("Occuarance of "+c+" is: "+count);
    }
}
