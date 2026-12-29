package corejava.exceptions;

public class Main {
    public static void main(String[] args) {
        ExceptionDemo demo = new ExceptionDemo();

        demo.performDivision(10, 0);
        System.out.println("---");

        try {
            demo.validateAge(20);
            demo.validateAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        }
    }
}