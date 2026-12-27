import java.util.Scanner;

public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Read a positive integer less than one hundred.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Print positive multiples of the input that are below one hundred.
        if (number > 0 && number < 100) {
            for (int multiple = number; multiple < 100; multiple += number) {
                System.out.println(multiple);
            }
        } else {
            System.out.println("The number must be positive and less than 100.");
        }
        input.close();
    }
}