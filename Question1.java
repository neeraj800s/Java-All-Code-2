//check if a given array is sorted or not
public class Question1 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,8,5};
        boolean check = true;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > arr[i+1]){
                //not sorted
                check = false;
                break;
            }
        }
        System.out.println("is sorted "+check); 
    }
}
