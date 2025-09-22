import java.util.Scanner;

public class Question7 {
    //find the second largest element in an given array

    static int FindMax(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    static int findSecondMax(int arr[]){
        int max = FindMax(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==max){
                arr[i]=Integer.MIN_VALUE;
            }
        }
        int secondMax = FindMax(arr);
        return secondMax;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of an array:");
        int size = scan.nextInt();

        int arr[] = new int[size];

        for(int i=0;i<size;i++){
            arr[i] = scan.nextInt();
        }

        System.out.println("second largest is:"+findSecondMax(arr));

        

    }
}
