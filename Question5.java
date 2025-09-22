public class Question5 {
    //find the unique number in a given array where all the elements are being repeted twice with one value being unique
    //[1,2,3,4,2,1,3] = find the 4 because the 4 is unique and all eleements are repeted

    static int FindUnique(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    arr[i] = -1;
                    arr[j] = -1;
                }
            }
        }
        int ans = -1;
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                ans = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,2,1,3};

        int result = FindUnique(arr);
        System.out.println("unique number is: "+result);
    }
    
}
