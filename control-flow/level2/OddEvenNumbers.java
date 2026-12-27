import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        // Read and validate the upper limit.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Print whether each value from one through the limit is odd or even.
        if (number > 0) {
            for (int counter = 1; counter <= number; counter++) {
                System.out.println(counter + (counter % 2 == 0 ? " is even" : " is odd"));
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}