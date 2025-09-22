public class First {

    public static class Hello{
        String name;
        int rollNO;
        double percent;
    }
    public static void main(String[] args){

        Hello obj = new Hello();
        obj.name = "neeraj";
        obj.rollNO = 12345;
        obj.percent = 76.33;
        System.out.println(obj.name+" "+obj.rollNO+" "+obj.percent);

        Hello s = new Hello();
        s.name = "naveen";
        s.rollNO = 32145;
        s.percent = 78.32;
        System.out.println(s.name+" "+s.rollNO+" "+s.percent);

    }
}
