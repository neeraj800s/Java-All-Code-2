public class Question10 {
    //given 2 integers a and b. swap the 2 given values using sum and difference method 

    static void swap(int a,int b){

        a = a+b;
        b = a-b;
        a = a-b;

        System.out.println("after swaping "+a+" and "+b);
    }
    public static void main(String[] args) {
        int a = 9;
        int b = 3;
        swap(a, b);
    }
}
