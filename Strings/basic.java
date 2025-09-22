package Strings;

public class basic {
    public static void main(String[] args) {
        String str = "hello Neeraj";
        String str2 = "hello neeraj"; 

        System.out.println(str.charAt(1));
        System.out.println(str.length());
        System.out.println(str.indexOf("e"));//return the first index of character
        System.out.println(str.compareTo(str2));
        //! if(str==str2) = 0 ; if(str > str2) > 0{lexicography}  ; if(str < str2) < 0{lexicographi}

        System.out.println(str.contains("eer"));//TODO return true if string contains "eer" ; 

        System.out.println(str.endsWith("sjhs"));


        String name = "MYNAME";
        System.out.println(name.toLowerCase());

        String myname = "myname";
        System.out.println(myname.toUpperCase());


        //TODO Concatination
        
        String s1 = "abc";
        String s2 = "def";
        System.out.println(s1.concat(s2));
        System.out.println(str+" "+str2);


        //TODO Substrings

        String d = "neeraj_shekhawat_800";

        System.out.println(d.substring(3));
        System.out.println(d.substring(3,6));//here 3 is includes and 6 is exclude
        

    }
}
