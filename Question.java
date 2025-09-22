//Count the number of the occurance of a particular element X.

import java.util.Scanner;

public class Question {
    public static void main(String[] args) {
        // int arr[] = {12,23,12,12,11,12,23,12,12};
        // int count =0;

        // int x = 12;
        // for(int i=0;i<arr.length;i++){
        //     if(x==arr[i]){
        //         count++;
        //     }
        // }
        // System.out.println("Bhai Tera " +x+ " itni bar aaya h :"+count);

        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n=scan.nextInt();

        int arr[] = new int[n];
        System.out.println("enter "+n+" elements:");
        for(int i=0;i<arr.length;i++){
            arr[i] = scan.nextInt();
        }

        System.out.println("enter the only on number that is in the array:");
        int x = scan.nextInt();

        int count=0;
        for(int i=0;i<arr.length;i++){
            if(x ==arr[i]){
                count++;
            }
        }
        System.out.println("the number "+x+" total count of is: "+count);
    }
}
