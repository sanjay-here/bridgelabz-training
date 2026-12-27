import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Read employee salary and years of service.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Apply the five percent bonus rule for service longer than five years.
        double bonus = yearsOfService > 5 ? salary * 0.05 : 0.0;
        System.out.printf("Bonus amount = %.2f%n", bonus);
        input.close();
    }
}