    //rotate the given array 'a' by k steps where k is non-negative
public class Question13 {

    static void rotate(int arr[],int k){

        int n = arr.length;
        k = k%n;
        int ans[] = new int[n];
        int j = 0;

        for(int i=n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for(int i=0;i<n-k;i++){
            ans[j++] = arr[i];
        }
        
        //print output
        for(int i=0;i<arr.length;i++){
            System.out.print(ans[i]+" ");
        }

    }

    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int k=3;
        rotate(arr, k);

    }
}