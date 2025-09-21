
public class getBit {
    public static void main(String[] args) {
        int position=2;
        int n=5;   //1 0 1 0
        int bitMask = 1<<position;  //0001<<2 = 1000
        
        if((bitMask & n)==0)
        {
            System.out.println("bit is 1");
        }
        else
        {
            System.out.println("bit was 0");
        }
    }
}
