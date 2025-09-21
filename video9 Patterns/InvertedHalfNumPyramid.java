    // 12345
    // 1234
    // 123
    // 12
    // 1

class InvertedHalfNumPyramid {
    public static void main(String[] args) {
        int n = 5;

        for (int i = n; i >= 1; i--) {       // rows: 5,4,3,2,1
            for (int j = 1; j <= i; j++) {   // print 1..i
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
