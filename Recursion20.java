import java.util.ArrayList;
public class Recursion20 {
    //!write a method to print the subsequences of a given String using recursion

    static ArrayList<String> getSubSequence(String name){

        ArrayList<String> ans = new ArrayList<>();
        if(name.length()==0){
            ans.add("");
            return ans;  
        }

        char currChar = name.charAt(0);

        ArrayList<String> smallAns = getSubSequence(name.substring(1));

        for(String ss : smallAns){
            ans.add(ss);
            ans.add(currChar+ss);
        }
        return ans;
    }
    public static void main(String[] args) {
        ArrayList<String> name = getSubSequence("ABC");

        for(String ss : name){
            System.out.println(ss);
        }

    }
}
