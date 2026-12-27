import java.util.Scanner;

public class GreatestProperFactorWhile {
    public static void main(String[] args) {
        // Read a positive integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Search downward using a while loop.
        if (number > 1) {
            int greatestFactor = 1;
            int counter = number - 1;
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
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