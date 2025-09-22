package Strings;

public class Builder {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("hello");
        
        str.setCharAt(0, 'n');
        System.out.println(str);

        str.append(" world");
        str.append(10);
        System.out.println(str);


        str.insert(0, 'H');
        System.out.println(str);

        str.deleteCharAt(0);
        System.out.println(str);
    }
}
