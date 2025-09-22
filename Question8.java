public class Question8 {
  //given an array 'a' consisting of integers.return the first value that is repetating in this array.if no value is being repeted return -1

  static int firstNumberRepeat(int arr[]){
    int n = arr.length;
    for(int i=0;i<n;i++){
        for(int j=i+1;j<n;j++){
            if(arr[i]==arr[j]){
                return arr[i];
            }
        }
    }
    return -1;
  }
    public static void main(String[] args) {
        int arr[] = {1,2,3,2,3};
        int res = firstNumberRepeat(arr);
        System.out.println(res);
    }
}