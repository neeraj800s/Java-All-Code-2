import java.util.Arrays;

public class Question21 {
    //!Move all zeros at the and of array
    public static void main(String[] args) {
        int arr[] = {5,0,4,3,0,2,1};

        int n = arr.length;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]==0 && arr[j+1]!=0){
                    //Swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                 }
            }
        }

        for(int i : arr){
            System.out.print(i+ " ");
        }
    }
}
