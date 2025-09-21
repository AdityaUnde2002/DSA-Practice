// 1
// 12
// 123
// 1234
// 12345


 class halfNumPyramid{
    public static void main(String[] args){
        int n=5;
        for(int i=1; i<=n; i++ ) //rows
        { 
            for(int j=1; j<=i; j++) 
            {
                System.out.print(j);
            }

            System.out.print("\n");
        } 
    }
 }