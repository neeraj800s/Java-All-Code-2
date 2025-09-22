import java.util.Scanner;

public class TWOArray1 {
    static void add(int[][]a, int r1,int c1 , int [][]b , int r2, int c2){
        if(r1!=r2 || c1!=c2){
            System.out.println("Wrong Input Addition Not Possible");
            return;
        }
        int sum[][] = new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                sum[i][j] = a[i][j] + b[i][j];
            }
            System.out.println();
        }

        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                System.out.print(sum[i][j]+" ");
            }
        }

         

    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size Of Rows:");
        int r1 = scan.nextInt();
        System.out.println("Enter The Size Of Column:");
        int c1 = scan.nextInt();

        int a[][] = new int[r1][c1];
        
        System.out.println("Enter The "+r1*c1 +" elements:");
        for(int i=0;i<r1;i++){
          for(int j=0;j<c1;j++){
             a[i][j] = scan.nextInt();
          }
        }

        System.out.println("Enter Second Matrix:");

        System.out.println("Enter the Size Of Rows:");
        int r2 = scan.nextInt();
        System.out.println("Enter The Size Of Column:");
        int c2 = scan.nextInt();

        int b[][] = new int[r2][c2];
        
        System.out.println("Enter The "+r2*c2 +" elements of Second Matrix:");
        for(int i=0;i<r2;i++){
          for(int j=0;j<c2;j++){
             b[i][j] = scan.nextInt();
          }
        }

        add(a, r1, c1, b, r2, c2);
    }
}
