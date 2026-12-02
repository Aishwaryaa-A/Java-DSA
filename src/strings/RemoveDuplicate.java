package strings;
import java.util.*;
public class RemoveDuplicate {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String a = s.nextLine();
        String b = "";
        for (int i = 0; i < a.length(); i++) {
            int count = 0;
            for (int j = 0; j < b.length(); j++) {
                if (a.charAt(i) == b.charAt(j)) {
                    count++;
                }

            }
            if(count == 0){
                b = b + a.charAt(i);
            }
        }
        System.out.println(b);
    }
}
