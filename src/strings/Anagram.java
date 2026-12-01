package strings;
import java.util.*;

public class Anagram {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = s.nextLine().toLowerCase();

        System.out.print("Enter second string: ");
        String b = s.nextLine().toLowerCase();

        int[] countA = new int[26];
        int[] countB = new int[26];

        if (a.length() != b.length()) {
            System.out.println("Not an anagram");
        }
        else {
            for (int i = 0; i < a.length(); i++) {
                countA[a.charAt(i) - 'a']++;
            }

            for (int i = 0; i < b.length(); i++) {
                countB[b.charAt(i) - 'a']++;
            }

            int flag = 0;

            for (int i = 0; i < 26; i++) {
                if (countA[i] != countB[i]) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                System.out.println("It is an anagram");
            }
            else {
                System.out.println("It is not an anagram");
            }
        }
    }
}
