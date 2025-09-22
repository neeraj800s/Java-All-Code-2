public class Recursion3 {
    //!Write A Java Program to print N to 1 Natural Number Using Recursion
    static void PrintNumber(int n){
       if(n==1){
        System.out.println(n);
        return;
       }
       System.out.println(n);
       PrintNumber(n-1);
    }
    public static void main(String args[]){
      int n = 5;
      PrintNumber(n);
    }
}
