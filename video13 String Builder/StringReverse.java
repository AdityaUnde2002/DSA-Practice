import java.util.*;

public class StringReverse {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("aytidA");
        System.out.println(sb);

        for(int i=0;i<sb.length()/2;i++){
            int front = i;
            int last = sb.length()-i - 1;

            char frontchar = sb.charAt(front);
            char lastchar = sb.charAt(last);

            sb.setCharAt(front, lastchar);
            sb.setCharAt(last, frontchar);

        }

        System.out.println(sb);
    }
}
