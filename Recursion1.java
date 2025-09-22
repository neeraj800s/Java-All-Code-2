import java.util.*;
public class Recursion1 {

    static void printNumber(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        printNumber(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        //!Sum Of N NAtural Number Using Recursion
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Number N:");
        int n = scan.nextInt();
        
        printNumber(n);

    }
}
