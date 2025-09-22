package Strings;

public class Question10 {
    public static void main(String[] args) {
        String name = "I Am An Engineer";

         String res[] = name.split(" ");
         String ans = "";
         for(int i=0;i<res.length;i++){
            StringBuilder sb = new StringBuilder(res[i]);
            sb.reverse();

            ans+=sb +" ";
         }

         System.out.println(ans);
    }
}
