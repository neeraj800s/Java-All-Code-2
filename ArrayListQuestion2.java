import java.util.ArrayList;
import java.util.Collections;

public class ArrayListQuestion2 {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(34);
        l1.add(56);
        l1.add(18);
        l1.add(45);
        l1.add(20);

        System.out.println("original list "+l1);

        Collections.sort(l1);
        System.out.println("After Sort In accendingOrder: "+l1);
        Collections.sort(l1,Collections.reverseOrder());
        System.out.println("Decending order sort is:"+l1);


        //String sorting

        ArrayList<String> l2 = new ArrayList<>();
        l2.add("Hello");
        l2.add("Neeraj");
        l2.add("Singh");
        l2.add("Shekhawat");

        Collections.sort(l2);
        System.out.println(" in accending order After Sorting:"+l2);
        Collections.sort(l2,Collections.reverseOrder());
        System.out.println("after sorting in descending order:"+l2);
    }
}
