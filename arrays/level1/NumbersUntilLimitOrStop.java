import java.util.Scanner;

public class NumbersUntilLimitOrStop {
    public static void main(String[] args) {
        // Create an array with capacity for at most ten positive values.
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;
        Scanner input = new Scanner(System.in);

        // Read values until ten are stored or a non-positive value is entered.
        while (true) {
            if (index == numbers.length) {
                System.out.println("The array is full.");
                break;
            }

            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }

            // Store each accepted number and move to the next array position.
            numbers[index] = value;
            index++;
        }

        // Add and display only the values that were actually entered.
        System.out.println("Numbers entered:");
        for (int position = 0; position < index; position++) {
            System.out.println(numbers[position]);
            total += numbers[position];
        }

        // Display the total of the accepted values.
        System.out.println("Total = " + total);
        input.close();
    }
}