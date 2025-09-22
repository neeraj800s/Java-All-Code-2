public class Constructor2 {

    public static class Fraction{
        int num;
        int den;
        public Fraction(int num , int den){
            this.den = den;
            this.num = num;
        }
    }
    public static void main(String[] args) {
        Fraction f1 = new Fraction(3,7);
        System.out.println(f1.den+"/"+f1.num);
        Fraction f2 = new Fraction(8, 7);
        System.out.println(f1.num+"/"+f1.den);
    }
}
