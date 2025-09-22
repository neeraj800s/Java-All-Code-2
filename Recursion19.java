public class Recursion19 {
    //!write a programme to check given String is palidrome or not
    static String reverse(String s , int index){
        if(index==s.length()) return "";
    
    String smallAns = reverse(s, index+1);
    return smallAns + s.charAt(index);
    }
    public static void main(String[] args) {
        String s = "level";
        int index = 0;
        String rev = reverse(s,index);
        if(rev.equals(s)){
            System.out.println("Palidrome");
        }
        else{
            System.out.println("not palidrome");
        }
    }
}
