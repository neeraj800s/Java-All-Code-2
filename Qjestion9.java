public class Qjestion9 {
    //Given two Integer a and b swap the two given values using temparory variables

    static void swap(int a , int b){
          System.out.println("original value before swaping: "+a+ " and " +b);
           
          int temp = a;
          a=b;
          b=temp;
          System.out.println("after swaping values: "+a+ " and "+b);
    }
    public static void main(String[] args) {
        int a = 9;
        int b = 3;
        // int arr[] = {1,2,3,4,5};
        swap(a, b);
    }
}
