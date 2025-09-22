package OOPsInJava;

public class Constructor {


    public static class Students{
        String name;
        int rollNO;
        double percent;

        public Students(String naam , int roll , double per){//Constructor
            name = naam;
            rollNO = roll;
            percent = per;

        }
    }
    public static void main(String[] args) {
       Students obj = new Students("neeraj",12345,76.33);
        System.out.println(obj.name);
        System.out.println(obj.rollNO);
        System.out.println(obj.percent);


    }
}
