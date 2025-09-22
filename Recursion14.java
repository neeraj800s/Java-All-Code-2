public class Recursion14 {
    //!Linear Search

 static int findIndex(int arr[],int target , int idx){

    if(idx >= arr.length) return -1;

    if(arr[idx] == target){
        return idx;
    }
    return findIndex(arr, target, idx+1);
 }

//   static boolean serach(int arr[] , int target , int idx){
//     if(idx >= arr.length){
//         return false;
//     }
      
//     if(arr[idx] ==target){
//         return true;
//     }
//     if(serach(arr, target, idx+1)){
//       return true;

//     }
//     else{
//         return false;
//     }
    
//   }
    public static void main(String[] args) {
        int arr[] = {12,23,45,56,67,78,18};
        int target = 18;
        int idx = 0;

        System.out.println(findIndex(arr, target, idx));

        // if(serach(arr, target, idx)){
        //     System.out.println("yes");
        // }
        // else{
        //     System.out.println("No");
        // }
    }
}
