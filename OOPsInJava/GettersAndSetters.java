package OOPsInJava;

public class GettersAndSetters {


    public static class MyStudent {
        String name;
        private int rollno;
        double percent;

        public int getrollno() {//getter
            return rollno;
        }
        public  void setrollno(int rollno){//Setters
          this.rollno = rollno;
        }

    }
    public static void main(String[] args) {
        MyStudent obj = new MyStudent();


        obj.setrollno(65);
        System.out.println(obj.rollno);


    }
}
