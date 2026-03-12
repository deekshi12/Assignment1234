package assignment2;

final class Demo {

    final int x = 10;

    final void display() {
        System.out.println("Final method");
    }
}

public class FinalTest {
    public static void main(String[] args) {
        Demo d = new Demo();
        System.out.println("Final variable: " + d.x);
        d.display();
    }
}