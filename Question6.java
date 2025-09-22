import java.util.Scanner;

public class Question6 {
    //find max value in an array:
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int size = scan.nextInt();
        int arr[] = new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i] = scan.nextInt();
        }

        int max = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }

        System.out.println("your maximum element is: "+max);
    }
}
