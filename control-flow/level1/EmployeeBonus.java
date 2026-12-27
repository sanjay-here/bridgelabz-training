import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Read salary and completed years of service.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Give a five percent bonus only when service exceeds five years.
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        // Display the calculated bonus.
        System.out.printf("Bonus amount = %.2f%n", bonus);
        input.close();
    }
}