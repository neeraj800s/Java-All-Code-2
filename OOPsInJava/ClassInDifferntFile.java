package OOPsInJava;
public class ClassInDifferntFile {
    //!Classes in different file 
    public static void main(String[] args) {
        Students obj = new Students();
        obj.name = "neeraj";
        obj.rollNo = 23123;
        obj.percent = 76.33;

        System.out.println(obj.name);
    }
}
