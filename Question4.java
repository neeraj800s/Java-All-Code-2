import java.util.Scanner;
// Find the total number of pairs in the array whose sum is equal to the three pairs
public class Question4 {

    static int PrintTriplets(int arr[],int target){
        int ans = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                for(int k=j+1;k<arr.length;k++){
                    if(arr[i]+arr[j]+arr[k] ==target){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int arr[] = {1,4,5,6,3};
        System.out.println("enter three sum target:");
        int target = scan.nextInt();


        int result = PrintTriplets(arr,target);
        System.out.println(result);
    }
}
