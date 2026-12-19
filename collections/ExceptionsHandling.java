package collections;
import java.util.Scanner;

public class ExceptionsHandling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // try {
        // int result = 10 / 2;

        // System.out.println(result);

        // } catch (ArithmeticException error) {
        // System.out.println("You cannot divide by zero.");
        // } finally {
        // System.out.println("Operation completed.");
        // }

        /*
         * two categories of exceptions are: checked and unchecked exceptions.
         * checked exceptions: These are exceptions the compiler requires you to handle
         * or declare.IOException, SQLException, FileNotFoundException
         * 
         * unchecked exceptions:These are not required to be handled or declared by the
         * compiler.
         * ArithmeticException.
         * NullPointerException
         * ArrayIndexOutOfBoundsException
         * IllegalArgumentException
         */

        // TASK 1
        // Declare two Integers
        int number1, number2;
        System.out.println("Enter number 1: ");
        number1 = scanner.nextInt();
        System.out.println("Enter number 2: ");
        number2 = scanner.nextInt();

        try {
            double result = number1 / number2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException error) {
            System.out.println("You cannot divide by zero");
        }
        System.out.println("Program completed.");
    }
}
