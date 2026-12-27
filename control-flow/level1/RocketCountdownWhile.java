import java.util.Scanner;

public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Read the starting countdown value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Count down to one using a while loop.
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
        System.out.println("Liftoff!");
        input.close();
    }
}