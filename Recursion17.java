public class Recursion17 {
    //!Remove all the occurance of 'a' from string s = "abcax"

    static String removeA(String s , int index){
    if(index==s.length()) return "";
    String smallAns = removeA(s,index+1);

    char currChar = s.charAt(index);

    if(currChar!='a'){
        return currChar + smallAns;
    }
    else{
        return smallAns;
    }
}
    public static void main(String args[]){
        String s = "neeraj";
        int index = 0;
        System.out.println(removeA(s, index));
    }
}
