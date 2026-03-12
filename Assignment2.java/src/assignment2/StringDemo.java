package assignment2;

public class StringDemo {
    public static void main(String[] args) {

        String s = "Hello";
        s = s + " World";
        System.out.println("String: " + s);

        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Java");
        System.out.println("StringBuilder: " + sb);

        StringBuffer sf = new StringBuffer("Hello");
        sf.append(" Students");
        System.out.println("StringBuffer: " + sf);
    }
}