import java.util.Scanner;

public class FactorsUsingWhile {
    public static void main(String[] args) {
        // Read a positive integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Use a counter and while loop to print proper factors.
        if (number > 0) {
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}