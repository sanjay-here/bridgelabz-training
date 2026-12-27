import java.util.Scanner;

public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Read and validate a positive integer limit.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Print FizzBuzz values using a while loop.
        if (number > 0) {
            int counter = 1;
            while (counter <= number) {
                if (counter % 15 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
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