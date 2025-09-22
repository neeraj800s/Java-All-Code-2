package Strings;

public class Question4 {
    //!the task is to toggle all the character of string i.e:lowercase to uppercase and uppercase to lowercase
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("NEEraj");

        //TODO  A = 65;
        //TODO  a = 97; 
        //TODO  0 = 48;

        for(int i=0;i<str.length();i++){
            boolean flag = true;//means character is already capital
            char ch = str.charAt(i);

            int ascii = (int)ch;

            if(ascii>=97){
                flag = false;
            }
            if(flag==true){
                ascii +=32;
                char dh = (char) ascii;
                str.setCharAt(i, dh);
            }
            else{
                ascii -=32;
                char dh = (char) ascii;
                str.setCharAt(i, dh);
            }

        }

        System.out.println(str);
    } 
}
