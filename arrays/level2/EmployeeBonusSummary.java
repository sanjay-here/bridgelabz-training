import java.util.Scanner;

public class EmployeeBonusSummary {
    public static void main(String[] args) {
        // Create arrays for ten employees' salaries, service years, bonuses, and new salaries.
        double[] salaries = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonuses = new double[10];
        double[] newSalaries = new double[10];
        Scanner input = new Scanner(System.in);

        // Read valid salary and service data for each employee.
        for (int index = 0; index < salaries.length; index++) {
            System.out.println("Employee " + (index + 1));
            System.out.print("Enter current salary: ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service: ");
            double years = input.nextDouble();

            // Reject invalid salary or service values and repeat this employee's input.
            if (salary <= 0 || years < 0) {
                System.out.println("Invalid input. Salary must be positive and service years cannot be negative.");
                index--;
            } else {
                salaries[index] = salary;
                yearsOfService[index] = years;
            }
        }

        // Initialize company-wide totals.
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Calculate each employee's bonus and new salary.
        for (int index = 0; index < salaries.length; index++) {
            double bonusRate = yearsOfService[index] > 5 ? 0.05 : 0.02;
            bonuses[index] = salaries[index] * bonusRate;
            newSalaries[index] = salaries[index] + bonuses[index];

            // Update the total bonus payout and salary totals.
            totalBonus += bonuses[index];
            totalOldSalary += salaries[index];
            totalNewSalary += newSalaries[index];

            // Display the old salary, bonus, and new salary for this employee.
            System.out.printf("Employee %d: Old Salary = %.2f, Bonus = %.2f, New Salary = %.2f%n",
                    index + 1, salaries[index], bonuses[index], newSalaries[index]);
        }

        // Display the company's overall salary and bonus totals.
        System.out.printf("Total bonus payout = %.2f%n", totalBonus);
        System.out.printf("Total old salary = %.2f%n", totalOldSalary);
        System.out.printf("Total new salary = %.2f%n", totalNewSalary);
        input.close();
    }
}