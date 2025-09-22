import java.util.Scanner;

public class TWOdArray5 {
    //given an integer n , return the first n rows of pascals triangle.
    //IN PASCALS TRIANGLE , each number is the sum of two numbers
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = scan.nextInt();

        int ans[][] = new int[n][];
        for(int i=0;i<n;i++){
            ans[i] = new int[i+1];
            ans[i][0]  = ans[i][i] = 1;
            for(int j=1;j<i;j++){
                ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }
        }
         for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[i].length;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
         }

    }
}
