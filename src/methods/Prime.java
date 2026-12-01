package methods;
import java.util.*;
public class Prime {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number to check: ");
        int a = s.nextInt();
        prime(a);
    }
    public static void prime(int a){
        int rem;
        int count = 0;
        for(int i = 2 ; i <= a ; i++){
             rem = a % i ;
             if(rem == 0){
                 count++;
             }
        }
        if(a < 2 || count > 1){
            System.out.print(a+" is not a prime");
        }
        else{
            System.out.print(a+" is a prime");
        }
    }
}
