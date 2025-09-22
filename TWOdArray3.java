import java.util.Scanner;

public class TWOdArray3 {
    //write a programme to display transpose of matrix entered by the user
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of rows:");
        int rows = scan.nextInt();
        System.out.println("enter the size of columns:");
        int cols = scan.nextInt();

        int arr[][] = new int[rows][cols];
        System.out.println("Enter "+rows*cols+" Elements");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
               arr[i][j] = scan.nextInt();
            }
        }

        //transpose of matrix:
        // System.out.println("transpose of matrix");
        int transpose[][] = new int[cols][rows];
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                transpose[i][j] = arr[j][i];
            }
        }
         
        //for print transpose

        System.out.println("Transpose of a matrix is:");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }

        
        
    }
}
