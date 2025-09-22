import java.util.*;
public class TwoDArray2{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Size Of Rows Of First Matrix:");
        int r1 = scan.nextInt();
        System.out.println("Enter The Size Of Columns Of First Matrix:");
        int c1 = scan.nextInt();

        int Matrix1[][] = new int[r1][c1];
        System.out.println("Enter The "+r1*c1+" Elements:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                Matrix1[i][j] = scan.nextInt();
            }
        }


        System.out.println("Enter The Size Of Rows Of Second Matrix:");
        int r2 = scan.nextInt();
        System.out.println("Enter The Size Of Columns Of Second Matrix:");
        int c2 = scan.nextInt();

        int Matrix2[][] = new int[r2][c2];
        System.out.println("Enter The "+r2*c2+" Elements:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                Matrix2[i][j] = scan.nextInt();
            }
        }
        

        if(c1!=r2){
            System.out.println("multiplication not allowed");
        }
        else{

        int mult[][] = new int[r1][c2];

        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    mult[i][j] = mult[i][j] + (Matrix1[i][k] * Matrix2[k][j]);
                }
            }
        }
        System.out.println("Multiplication of Matrix1 and Matrix2 Is:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(mult[i][j] + " ");
            }
            System.out.println();
        }
    }

    }
}