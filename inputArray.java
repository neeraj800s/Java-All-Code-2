import java.util.Scanner;

public class inputArray {
    public static void main(String[] args) {
        Scanner scan  = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = scan.nextInt();

        int arr[] = new int[size];
        System.out.println("enter the "+size+ " Elements:");
        for(int i=0;i<arr.length;i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("You Entered Array Is: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
