import java.util.Scanner;

public class GreatestProperFactorFor {
    public static void main(String[] args) {
        // Read a positive integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Search downward from the number just below the input.
        if (number > 1) {
            int greatestFactor = 1;
            for (int counter = number - 1; counter >= 1; counter--) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
            }
            System.out.println("Greatest factor other than itself = " + greatestFactor);
        } else if (number == 1) {
            System.out.println("1 has no positive factor beside itself.");
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}