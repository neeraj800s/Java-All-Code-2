import java.util.*;
public class Recursion7 {
    //? Return The Count Of Digits In A Given Number N; khud se karna h
    //?Given a number num and a value k. print k multiples of num
    static void printMultiples(int n , int k){
        if(k==1){
            System.out.println(n);
            return;
        }
        printMultiples(n, k-1);
        System.out.println(n*k);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = scan.nextInt();
        System.out.println("Enter K:");
        int k = scan.nextInt();
        printMultiples(n, k);
    }
    
}
