//find the maximum element in an array
public class Array2 {
    public static void main(String[] args) {
        int arr [] = {12,34,45,56};

        int maximum = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maximum){
                maximum = arr[i];
            }
            
        }
        System.out.println(maximum);
    }
}
