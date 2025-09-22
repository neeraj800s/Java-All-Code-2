package Strings;

public class Question9 {
    //counts the vowels

    public static void main(String[] args) {
       String name = "hello World";
       int count  = 0;

       String vowels = "aeiou";
        for(int i=0;i<name.length();i++){
            char ch = name.charAt(i);
            for(int j=0;j<vowels.length();j++){
                char dh = vowels.charAt(j);
                if(ch==dh){
                    count++;
                }
            }
            
        }
       System.out.println(count);
    }
}
