
public class setBit {
    public static void main(String[] args) {
        int position=1;
        int n=5;  
        int bitMask = 1<<position;  
        
        int new_n = (bitMask | n);
        System.out.println(new_n);
        
    }
}
