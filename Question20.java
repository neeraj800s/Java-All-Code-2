public class Question20 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};

        int myNum = 8;
        int count = 0;
        for(int i=0;i<arr.length;i++){
               if(myNum > arr[i]){
                System.out.print(arr[i]+" ");
                count++;
               }
        }
        System.out.println("Elements smaller then a "+myNum+" is: "+count);
    }
}
