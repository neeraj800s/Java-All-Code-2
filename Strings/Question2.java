package Strings;

public class Question2 {
    //!GIven a String s , print all the substrings of s
    public static void main(String[] args) {
        String s  = "abcd";
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length()+1;j++){
                System.out.print(s.substring(i, j)+" ");
            }
        }
    }
}
