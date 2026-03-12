package assignment2;

import java.io.*;

public class ExceptionDemo {
    public static void main(String[] args) {

        try {
            FileReader f = new FileReader("test.txt"); // checked
        } catch (Exception e) {
            System.out.println("Checked Exception");
        }

        int a = 10, b = 0;

        try {
            int c = a / b; // unchecked
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception");
        }
    }
}