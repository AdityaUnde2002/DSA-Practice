import java.util.Scanner;

class arraysEg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");
        int size = sc.nextInt();

        int numArray[] = new int[size];
        for (int i = 0; i < size; i++) // input
        {
            System.out.println("Enter the number at position " + i + " : ");
            numArray[i] = sc.nextInt();
        }

        System.out.println("The array is");
        for (int i = 0; i < size; i++) // output
        {
            System.out.println(numArray[i]);
        }

        System.out.println("Enter  the number you want to search in the array : ");
        int find = sc.nextInt();
        boolean found=false;

        for (int i = 0; i < size; i++) // search
        {
            if (numArray[i] == find) 
            {
                System.out.println("number found at position "+i);
                found=true;
            }
                
            

        }

        if (found==false) {
            System.out.println("Number not found.");
        }

    }
}