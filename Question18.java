public class Question18 {
    public static void main(String[] args) {
        // int arr[] = {1,2,3,4,5,6,7,8,9,10};
        // int n = arr.length;
        // int ans[] = new int[n];
        // ans[0] = arr[0];

        // for(int i=1;i<n;i++){
        //     ans[i] = ans[i-1] + arr[i];
        // }

        // for(int i=0;i<n;i++){
        //     System.out.print(ans[i]+" ");
        // }

        //without using a new array

        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int n = arr.length;
        for(int i=1;i<n;i++){
            arr[i] = arr[i-1] + arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
