public class Recursion18 {
    //!Write a Programme to print the reverse of a string using recursion
    static String reverse(String s , int index){
        if(index==s.length()){
            return "";
        }
        String smallAns = reverse(s, index+1);
        return smallAns + s.charAt(index);
    }
    public static void main(String[] args) {
        String s  = "neeraj singh";
        int index = 0;
        System.out.println(reverse(s, index));

    }
}
