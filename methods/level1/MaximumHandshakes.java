import java.util.Scanner;
public class MaximumHandshakes {
    // Calculate the maximum unique handshakes among students.
    public static long calculateHandshakes(int numberOfStudents) {
        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;
        return handshakes;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: "); int numberOfStudents = input.nextInt();
        if (numberOfStudents < 0) { System.out.println("Invalid number of students."); }
        else { long handshakes = calculateHandshakes(numberOfStudents); System.out.println("Maximum handshakes = " + handshakes); }
        input.close();
    }
}
