import java.util.Scanner;

public class Recursion5 {
    //?Print The Fibbonacci Series Using Recursion
    //!0,1,1,2,3,5,8,13,21 --------- nth;
    static int Fibbonacci(int n){
        if(n==0 || n==1){
            return 1;
        }
        return Fibbonacci(n-1) + Fibbonacci(n-2);
    }
    static void printSeries(int n){
        for(int i=0;i<=n;i++){
            System.out.print(Fibbonacci(i)+" ");
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The N number To PRint the Fibbonacci Seies:");
        int n = scan.nextInt();
        printSeries(n);
        // System.out.println(Fibbonacci(n));
    }
}
