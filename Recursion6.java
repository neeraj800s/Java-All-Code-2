//?  Given An Integer , Find out The Sum Of Its Digits Using Recursion.

public class Recursion6 {

     
    static int sum(int n){
        if(n>=0 && n<=9){
            return n;
        }
        return sum(n/10) + n%10;
        
    }
    public static void main(String[] args) {
        int n = 123456;
        int ans = sum(n);
        System.out.println(ans);
    }
}