package Strings;

// import java.util.Scanner;

public class sabkuck {
    public static void main(String[] args) {
        // Scanner scan = new Scanner(System.in);

        String str = "abc";
        str = str+"def";
        str+='c';//pahle ye string me convert hota h fir print karta h
        str += 10;//pahle ye string me convert hota h
        System.out.println(str);

        System.out.println("abc"+10+20);//output = abc1020; because left to right chalta h kyoki both operator are same
        System.out.println(10+20+"abc");//output = 30abc;

    }
}
