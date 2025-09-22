public class Question11 {
    //reverse an array consisting of integer values
    static void reverse(int arr[]){
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50,60};
        reverse(arr);
    }
}
