import java.util.Scanner;

class searchTwoDArray {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("No of rows : ");
        int rows = sc.nextInt();

        System.out.println("No of columns : ");
        int cols = sc.nextInt();

        int[][] MyArray = new int[rows][cols];
        
        //Input
        for(int i=0; i<rows; i++ )
        {
            for(int j=0; j<cols; j++)
            {
                System.out.println("Enter the value at "+ i +" " +j+ " position");
                MyArray[i][j]=sc.nextInt();
            }
        }

        //Output
        for(int i=0; i<rows; i++ ) 
        {
            for(int j=0; j<cols; j++)
            {
                System.out.print(MyArray[i][j]+" " );
            }

            System.out.print("\n");
        }

        //Search
        System.out.println("Enter the value to search in the 2d array : ");
        int toSearch = sc.nextInt();
        boolean flag=false;

        for(int i=0; i<rows; i++ ) 
        {
            for(int j=0; j<cols; j++)
            {
                if(MyArray[i][j]== toSearch)
                {
                    System.out.println("Value found at index "+i+" " +j+" position");
                    flag=true; 
                }  
            }
        }

        if (flag==false) 
        {
            System.out.println("Value not found in array.");
        }

    }
}