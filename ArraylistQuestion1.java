import java.util.ArrayList;

public class ArraylistQuestion1 {
    //reverse a given arraylist

    static void reverseList(ArrayList<Integer> l1){
          int i = 0;
          int j = l1.size()-1;
          while(i<j){
            Integer temp = Integer.valueOf(l1.get(i));
            l1.set(i ,  l1.get(j));
            l1.set(j , temp);
            i++;
            j--;  
          }
    }
    public static void main(String[] args) {
        ArrayList<Integer>l1 = new ArrayList<>();

        l1.add(0);
        l1.add(10);
        l1.add(3);
        l1.add(5);
        l1.add(22);
        l1.add(10);

        System.out.println("original list: "+l1);
        reverseList(l1);
        System.out.println("reversed list:" +l1);
    }
}
