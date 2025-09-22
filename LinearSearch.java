public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {2,5,6,7,8};
         

        int search  = 7;
        for(int i=0;i<arr.length;i++){
            if(search==arr[i]){
                System.out.println("search found at index: "+i);
            }
        }
    }
}
