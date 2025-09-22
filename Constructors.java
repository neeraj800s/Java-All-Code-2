class algebra{
        int a;
        int b;
        algebra(int x,int y){
            System.out.println("hello");
            a=x;
            b=y;
        }
        int add(){
        int ans = a+b;
        return ans;
        }
        int sub(){
        int ans = a-b;
        return ans;
        }
        int mult(){
        int ans = a*b;
        return ans;
        }

}

public class Constructors {
    public static void main(String[] args) {
     algebra obj = new algebra(5,7);
     int ans = obj.add();
     System.out.println(ans);
     int ans2 = obj.sub();
     System.out.println(ans2);
     int ans3 = obj.mult();
     System.out.println(ans3);

    }
}


