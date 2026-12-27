import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {
        // Read the year to check.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Combine the Gregorian leap-year rules into one logical condition.
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year");
        } else if (year < 1582) {
            System.out.println("Year must be 1582 or later for the Gregorian calendar.");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}