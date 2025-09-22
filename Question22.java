public class Question22 {
    //!given a array of fruits sort it ti in lexicographical order using the selection sort

    public static void main(String[] args) {
        String arr[] = {"kiwi","apple","papaya","mango"};

        for(int i=0;i<arr.length-1;i++){
            int min = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j].compareTo(arr[min]) < 0){
                    min = j;
                }
            }
            //swap
            String temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp; 
        }

        for(String i : arr){
            System.out.print(i+" ");
        }
    }
}
