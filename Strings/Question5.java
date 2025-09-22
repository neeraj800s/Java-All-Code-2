package Strings;

public class Question5 {
    //!Given a string s return the palidrome or not
    public static void main(String[] args) {
        String str = "abcdcba";

        int i=0;
        int j=str.length()-1;
        boolean flag = true;
        while (i<j) {
            if(str.charAt(i)!=str.charAt(j)){
                System.out.println("not palidrome");
                flag = false;
                break;
            }
            i++;
            j--;

        }

        if(flag==true) System.out.println("palidrome");
        else System.out.println("not palidrome");








        // StringBuilder gtr = new StringBuilder(str);
        // gtr.reverse();
        // String s = gtr +"";
        // if(str.equals(s)){
        //     System.out.println("palindrome");
        // }
        // else{
        //     System.out.println("not palidrme");
        // }

    }
}
