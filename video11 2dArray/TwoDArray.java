import java.util.Scanner;

class TwoDArray
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows : ");
        int rows=sc.nextInt();

        System.out.println("Enter the number of cols :");
        int cols=sc.nextInt();

        int[][] TwoDArr = new int[rows][cols];

        for(int i=0;i<rows;i++)//rows
        {
            for(int j=0;j<cols;j++)
            {
                System.out.println("Enter the value at "+ i +" " +j+ " position");
                TwoDArr[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<rows;i++)//rows
        {
            for(int j=0;j<cols;j++)
            {
                System.out.println("The value at "+i+" "+j+" position is "+TwoDArr[i][j]);
            }
        }

    }
}