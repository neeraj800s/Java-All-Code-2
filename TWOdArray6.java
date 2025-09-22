import java.util.Scanner;

public class TWOdArray6 {
    // spiral order
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("ENTER ROWS AND COLUMNS:");
        int r = scan.nextInt();
        int c = scan.nextInt();

        int[][] matrix = new int[r][c];
        System.out.println("Enter " + r * c + " Elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = scan.nextInt();
            }
        }

        System.out.println("The matrix in spiral order is:");
        int topRow = 0, bottomRow = r - 1;
        int leftCol = 0, rightCol = c - 1;
        int totalElements = 0;

        while (totalElements < r * c) {
            // Traverse top row
            for (int j = leftCol; j <= rightCol && totalElements < r * c; j++) {
                System.out.print(matrix[topRow][j] + " ");
                totalElements++;
            }
            topRow++;

            // Traverse right column
            for (int i = topRow; i <= bottomRow && totalElements < r * c; i++) {
                System.out.print(matrix[i][rightCol] + " ");
                totalElements++;
            }
            rightCol--;

            // Traverse bottom row
            for (int j = rightCol; j >= leftCol && totalElements < r * c; j--) {
                System.out.print(matrix[bottomRow][j] + " ");
                totalElements++;
            }
            bottomRow--;

            // Traverse left column
            for (int i = bottomRow; i >= topRow && totalElements < r * c; i--) {
                System.out.print(matrix[i][leftCol] + " ");
                totalElements++;
            }
            leftCol++;
        }
    }
}
