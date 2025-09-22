//find the smallest and largest element in an array and return a new array of samllest and largest

import java.util.Arrays;

public class Question2 {

    static int[] smallestAndLargest(int[] arr){
        Arrays.sort(arr);
        int[] ans = {arr[0], arr[arr.length-1]};
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {1,4,2,5,3};
        int ans[] = smallestAndLargest(arr);
        System.out.println("smallest: "+ans[0]);
        System.out.println("largest: "+ans[1]);
    }
}
