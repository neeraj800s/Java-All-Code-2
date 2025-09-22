import java.util.Scanner;

public class Recursion10 {
    // ! Find Gcd Using Recursion

    static int gcd2(int x ,int y){
        if(y==0){
            return x;
        }
        return gcd2(y, x%y);

    }
    //TODO (Second Method of gcd) static int gcd(int x , int y){
    //     while(x%y!=0){
    //         int rem = x%y;
    //         x = y;
    //         y = rem;
    //     }
    //     return y;
    // }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = scan.nextInt();
        System.out.println("Enter Second Number:");
        int  b = scan.nextInt();
        System.out.println(gcd2(a, b));
        
        // int gcd = 1;

        // int min = (a < b) ? a : b;

        // for(int i = 1;i<=min;i++){
        //     if(a%i==0 && b%i==0){
        //         gcd = i;
        //     }
        // }
        // System.out.println("GCD IS : "+gcd);
    }
}
