public class Recursion11{
    //! print the  array using recursion

    static void printArr(int arr[] , int index){
        if(index==arr.length){
            return;
        }
        // if(arr[]==0){

        // }

        else{
                System.out.println(arr[index]);
                printArr(arr, index+1);
        }
    }
     public static void main(String[] args) {
        int arr[] = {12,13,14,15,16,27};
        int index = 0;
        printArr(arr, index);

    }
}