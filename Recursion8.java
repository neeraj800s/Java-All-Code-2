public class Recursion8 {
    static int pow(int p , int q){
        if(q==0) return 1;

        return pow(p, q-1) * p;
    }
    public static void main(String[] args) {
        //? Given Two Numbers P And Q Find The Value p ka sqare q Using A Recursive Function
        System.out.println(pow(5, 4));
    }
}
