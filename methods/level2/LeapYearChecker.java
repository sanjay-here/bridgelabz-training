import java.util.Scanner;
public class LeapYearChecker {
    // Check Gregorian leap-year rules.
    public static boolean isLeapYear(int year) { return year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)); }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter year: "); int year = input.nextInt();
        if (year < 1582) System.out.println("Year must be 1582 or later.");
        else System.out.println(isLeapYear(year) ? "Leap Year" : "Not a Leap Year");
        input.close();
    }
}
