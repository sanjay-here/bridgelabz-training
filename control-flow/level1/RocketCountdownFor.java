import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        // Read the starting countdown value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Count down to one using a for loop.
        for (int value = counter; value >= 1; value--) {
            System.out.println(value);
        }
        System.out.println("Liftoff!");
        input.close();
    }
}