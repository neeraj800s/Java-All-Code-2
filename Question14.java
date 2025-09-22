public class Question14 {
    // sort an array consisting of only 0s and 1s
    public static void main(String[] args) {
        int arr[] = {0,1,0,1,0,1,0,1,0,1};
        int n = arr.length;
        int left = 0;
        int right = n-1;

        while (left < right) {
            if (arr[left] == 1 && arr[right] == 0) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            } 
            else if (arr[left] == 0) {
                left++;
            } 
            else if (arr[right] == 1) {
                right--;
            } 
            else {
                // agar dono same (1,1 ya 0,0) mile to deadlock avoid karne ke liye
                left++;
                right--;
            }
        }

        System.out.println("sorted array is:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
