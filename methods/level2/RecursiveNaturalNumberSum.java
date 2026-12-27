import java.util.Scanner;
public class RecursiveNaturalNumberSum {
    // Calculate the sum recursively with zero as the base case.
    public static long recursiveSum(int number) { if (number <= 0) return 0; return number + recursiveSum(number - 1); }
    // Calculate the same sum using the arithmetic-series formula.
    public static long formulaSum(int number) { return (long) number * (number + 1) / 2; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter a natural number: "); int number = input.nextInt();
        if (number < 1) System.out.println("Invalid natural number.");
        else { long recursiveResult = recursiveSum(number), formulaResult = formulaSum(number); System.out.println("Recursive sum = " + recursiveResult); System.out.println("Formula sum = " + formulaResult); System.out.println("Results match = " + (recursiveResult == formulaResult)); }
        input.close();
    }
}
