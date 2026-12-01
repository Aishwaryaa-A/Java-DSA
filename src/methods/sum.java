package methods;
import java.util.*;
public class sum {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter two numbers to add: ");
        int a = s.nextInt();
        int b = s.nextInt();
        sum(a , b);
    }
    public static void sum(int a ,int b){
        int c = a + b;
        System.out.print("Sum = "+c);
    }
}
