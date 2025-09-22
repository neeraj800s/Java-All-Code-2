import java.util.Arrays;

public class ArrayReference {
    public static void main(String[] args) {
        int arr[] = {10,23,34,45,56};
        

        System.out.println("Original array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();



        //code to copy arr to arr2[];
        // int arr2[] = arr;
        // int arr2[] = arr.clone();
        // int arr2[] = Arrays.copyOf(arr, arr.length); 
        int arr2[] = Arrays.copyOfRange(arr,0,arr.length ); 
        System.out.println("copyies array");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();

        //changing arr2 
        arr2[0] = 0;
        arr2[1] = 0;
        System.out.println("copying and after changing array:");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        System.out.println("without copying after without changing:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
