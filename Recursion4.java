import java.util.Scanner;

public class Recursion4 {
    //?Find The Factorial Of N Number Using Recursion
    static int factorial(int n){
        if(n==0){
        return 1;
        }
          int ans = n*factorial(n-1);

          return ans;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Number To calculate Its Factorial:");
        int n = scan.nextInt();
        System.out.println(factorial(n));
    }
}
