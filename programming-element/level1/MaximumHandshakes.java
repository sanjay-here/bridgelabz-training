// Import Scanner to read the number of students.
import java.util.Scanner;

// Define the class that calculates the maximum possible handshakes.
public class MaximumHandshakes {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the number of students.
        System.out.print("Enter the number of students: ");
        // Read the number of students entered by the user.
        int numberOfStudents = input.nextInt();
        // Calculate the maximum handshakes using n multiplied by n minus one, divided by two.
        long maximumHandshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;
        // Display the maximum number of possible handshakes.
        System.out.println("The maximum number of handshakes is " + maximumHandshakes);
        // Close the Scanner after reading the input.
        input.close();
    }
}
