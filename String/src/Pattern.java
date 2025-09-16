public class Pattern {
    public static void main(String[] args) {
           pattern3(4);
//        for(int i=0;i<2*n;i++){
//            int totalcolumsinrow= (i > n) ? ((2 * n) - i) : i;
//            int spaces=n-totalcolumsinrow;
//            for(int k=0;k<spaces;k++){
//                System.out.print(" ");
//            }
//            for(int j=0;j<totalcolumsinrow;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
    }

    static void pattern2(int n){
        for(int i=1;i<=2*n;i++){
            int totalcols= i>n ? 2*n-i :i;
            for(int k=0;k<=n-totalcols;k++){
                System.out.print(" ");
            }
            for(int j=totalcols;j>=1;j--){
                System.out.print(j);
            }
            for(int j=2;j<=totalcols;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pattern3(int n){
        int og=n;
           n=2*n;
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                int cols=og-Math.min(Math.min(col,row),Math.min(n-col,n-row));
                System.out.print(cols+"  ");
            }
            System.out.println();

        }
    }

    }

