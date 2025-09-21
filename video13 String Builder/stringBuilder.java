import java.util.*;

public class stringBuilder{
    public static void main(String[] args)
    {
        StringBuilder sb = new StringBuilder("Data Structure using Java.");
        System.out.println(sb);

        //charAt 
        System.out.println(sb.charAt(2));


        //set Char at
        sb.setCharAt(0,'P');
        System.out.println(sb);

        //insert
        sb.insert(14, 's');
        System.out.println(sb);

        //delete
        sb.delete(0, 5);
        System.out.println(sb);

        sb.append("Programming Language");
    }
}