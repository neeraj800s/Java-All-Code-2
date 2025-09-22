public class Recursion15 {
    //!Given an array arr of size N and an integer x. the task is to find all the indics of the integer x in the array
   static void findAllIndex(int arr[] , int target , int index){

    if(index >= arr.length){
        return;
    }

    if(arr[index]==target){
        System.out.println(index);
    }
    findAllIndex(arr, target, index+1);
   }
    public static void main(String[] args) {
        int arr[] = {1,2,3,2,2,5};
        int target = 2;
        int index = 0;
        findAllIndex(arr, target, index);
    }
}
