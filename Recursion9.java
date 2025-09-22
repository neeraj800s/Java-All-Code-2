import java.util.Scanner;

public class Recursion9 {
    //?GIven A Number N Find The Sum OF Natural Numbers Till n But with Alternate sign.
    //example = 1-2+3-4+5 = 3
    static int seriesSum(int n){
        if(n==0){
            return 0;
        }
        if(n%2!=0){
        return seriesSum(n-1) + n;
        }
        else{
            return seriesSum(n-1) - n;
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = scan.nextInt();
        System.out.println(seriesSum(n));

    }
}
