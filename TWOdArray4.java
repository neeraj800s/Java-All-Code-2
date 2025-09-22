import java.util.Scanner;

public class TWOdArray4 {
    //trun a matrix by 90 degree in a clockwise direction without using an extra spaces
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Size Of rows:");
        int rows = scan.nextInt();
        System.out.println("Enter The Size Of Columns:");
        int cols = scan.nextInt();

        int arr[][] = new int[rows][cols];

        System.out.println("Enter "+rows*cols+" Elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j] = scan.nextInt();
            }
        }

        System.out.println("Your Original Matrix Is:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        //transpose of matrix:

        //90 degree rotate karne k liye sabse pahle transpose kar lenge fir ek ek row ko reverse kar denge
        System.out.println("Transpose of matrix in place:");
        for(int i=0;i<cols;i++){
            for(int j=i;j<rows;j++){
                //swap
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        System.out.println("after transpose the result is:");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        //reverse of each row to rotate 90 degree
        System.out.println("reverse the each row of transpose matrix that is one d array:");
        for(int i=0;i<rows;i++){
        int left = 0;
        int right = cols-1;
        while (left < right) {
            int temp = arr[i][left];
            arr[i][left] = arr[i][right];
            arr[i][right] = temp;
            left++;
            right--;
        }
    }

    for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }





    }
}
