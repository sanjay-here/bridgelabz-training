import java.util.Scanner;

public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Read a positive integer less than one hundred.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Print positive multiples of the input using a while loop.
        if (number > 0 && number < 100) {
            int multiple = number;
            while (multiple < 100) {
                System.out.println(multiple);
                multiple += number;
            }
        } else {
            System.out.println("The number must be positive and less than 100.");
        }
        input.close();
    }
}