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

    public static class FullPyramid {
        public static void main(String[] args){
            for(int i = 1; i <= 5 ; i++){

                for(int j = 1 ; j <= 5-i ; j++){
                    System.out.print("  ");
                }
                for(int k = 1; k <= 2*i-1 ; k++){
                    System.out.print("* ");
                }
                    System.out.println();
            }
        }
    }
}
