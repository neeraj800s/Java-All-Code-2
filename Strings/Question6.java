package Strings;

public class Question6 {
    //!Given a string s return the number of palidromic substrings in it.
    public static void main(String[] args) {
        String str = "abcd";

        int i=0;
        int j=str.length()-1;
        int count = 0;
        boolean flag = true;
        while (i < j) {
            if(str.charAt(i) != str.charAt(j)){
                flag=false;
                break;
            }
            i++;
            j--;
        }

        for(i=0;i<str.length();i++){
            for(j=j+1;j<str.length();j++){
                if(flag==true){
                    System.out.println(str.substring(i,j));
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
