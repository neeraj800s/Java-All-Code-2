public class Second {
    //!Passing Class to function
    public static class myClass {
      String name;
      int rollNo;
      double percent;
    }
    public static void change(myClass s){
      s.name = "rohan";
    }
    public static void main(String[] args) {
        myClass sc = new myClass();
        sc.name = "neeraj";
        sc.rollNo = 12345;
        sc.percent = 65.66;

        System.out.println(sc.name);
        change(sc);
        System.out.println(sc.name);

        // sc.name = "Naveen";//!Updating the value
        // System.out.println(sc.name);

    }
}
