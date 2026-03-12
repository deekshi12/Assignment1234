package assignment2;

public class AgeCheck {

    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18)
                throw new Exception("Age is less than 18");

            else
                System.out.println("Eligible to vote");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
