package Strings;

public class Question3 {
    //!Reverse a String and delete (i,j);
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Neeraj");

        str.reverse();
        System.out.println(str);

        str.reverse();
        System.out.println(str);
         
        str.delete(2, 4);
        System.out.println(str);
    }
}
