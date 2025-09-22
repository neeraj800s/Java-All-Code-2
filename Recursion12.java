public class Recursion12 {
    //!Print The Max Value Of Array

    static int printMax(int arr[],int index){
        // int max = Integer.MIN_VALUE;
        if(index==arr.length-1){
            return arr[index];
        }
        
       return Math.max(arr[index], printMax(arr, index+1));
    }
    public static void main(String[] args) {
        int arr[] = {12,14,10,8,76,56,65};
        int index = 0;
        System.out.println(printMax(arr, index));
    }
}
