package StringBuilder;
import java.util.*;
public class StringBuilderBasics {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Java");
        System.out.println(sb);
        sb.append(" Programming");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
    }
}
