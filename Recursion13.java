public class Recursion13 {
    //!Sum of All Element in a array using recursion
    static int sumOfArray(int arr[] , int index){
        if(index==arr.length){
            return 0;
        }

        int smallAns = sumOfArray(arr, index+1);

        return smallAns+arr[index];
    }
    public static void main(String[] args) {
        int arr[] = {2,3,5,20,1};
        int index = 0;
        System.out.println(sumOfArray(arr, index));
    }
}
