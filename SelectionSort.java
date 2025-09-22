public class SelectionSort {

    static void SelectionSort(int arr[]){
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int minElement = i;

            for(int j = i+1;j<n;j++){
                if(arr[j] < arr[minElement]){
                    minElement=j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[minElement];
            arr[minElement] = temp;

        }
    }
    public static void main(String[] args) {
        int arr[] = {7,4,5,1,2};
        SelectionSort(arr);

        for(int i : arr){
            System.out.print(i+" ");
        }

    }
}
