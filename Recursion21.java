public class Recursion21 {
    //!Given A String , write a method to print all its subsequence
    static void printSubSequence(String s , String currAns){

        if(s.length()==0){
            System.out.println(currAns);
            return;
        }
        char currChar = s.charAt(0);
        String remAns = s.substring(1);
        printSubSequence(remAns, currAns+currChar);
        printSubSequence(remAns, currAns);

    }
    public static void main(String[] args) {
        printSubSequence("ABC", "");
        
    }
}
