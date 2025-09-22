import java.util.Scanner;
//Find the total number of pairs in the array whose sum is equal to the given value
public class Question3 {
    static int pairSum(int arr[],int target){
        int n  = arr.length;
        int ans = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i] + arr[j]==target){
                    ans++;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {4,6,3,5,8,2};
        Scanner scan = new Scanner(System.in);
        System.out.println("enter target sum:");
        int target = scan.nextInt();
       int result  =  pairSum(arr, target);
       System.out.println(result);

    }
}
