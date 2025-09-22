import java.util.ArrayList;

public class ArrayListWrapperClas {
    public static void main(String[] args) {
        // Integer i = Integer.valueOf(8);
        // System.out.println(i);

        // Float f = Float.valueOf(1.9f);
        // System.out.println(f);

        // Boolean tf = Boolean.valueOf(true);
        // System.out.println(tf);

        // Character ch = Character.valueOf('A');
        // System.out.println(ch);

        // Long l = Long.valueOf((long)15.99);
        // System.out.println(l);


        //ArrayList

        // ArrayList<Integer> l1 = new ArrayList<>();
        // ArrayList<Float> l2 = new ArrayList<>();
        // ArrayList<Boolean> l3 = new ArrayList<>();


        ArrayList <Integer> l1 = new ArrayList<>();
        //FirstMethod = //add() => is used to add new Element
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        l1.add(9);


        //get the element at index i;
        System.out.println(l1.get(1));
        
        //print with for loop
        for(int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }

        //prints the arraylist directly
        System.out.println(l1); 

        //adding element at index i
        l1.add(1,100);
        System.out.println(l1);

        //modifying eleemnt at index i
        l1.set(1, 10);
        System.out.println(l1);

        //removing eleemnt at index i
        l1.remove(1);
        System.out.println(l1);

        //removing a element we don't know index
        l1.remove(Integer.valueOf(8));
        System.out.println(l1);
        
        
        //checking if an Element exists
        boolean ans = l1.contains(Integer.valueOf(29));
        System.out.println(ans);


        //important

        //if we do not specify our Wrapper class then we can put anything inside list
        
        ArrayList l = new ArrayList();

        l.add("neeraj");
        l.add(5);
        l.add(1.9);

        System.out.println(l);

        ArrayList<Integer> l2 = new ArrayList<>();
        
        l2.add(18);
        l2.add(45);
        l2.add(56);
        l2.add(18);
        l2.add(56);
        l2.add(20);
        l2.add(45);

        int index = l2.indexOf(45);
        System.out.println(index);

        int lastIndex = l2.lastIndexOf(45);
        System.out.println(lastIndex);

        Boolean res  = l2.isEmpty();
        System.out.println(res);
    }   
}
