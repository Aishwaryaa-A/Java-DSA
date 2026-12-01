package methods;
import java.util.*;
public class Largest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter three numbers to check: ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        max(a, b, c);
    }

    public static void max(int a, int b, int c) {
        if (a >= b && a >= c) {
            System.out.print(a + " is the largest");
        } else if (b >= a && b >= c) {
            System.out.print(b + " is the largest");
        } else {
            System.out.print(c + " is the largest");
        }
    }
}
