import java.util.Scanner;
public class QuotientRemainder {
    // Return quotient at index zero and remainder at index one.
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[]{number / divisor, number % divisor};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number and divisor: ");
        int number = input.nextInt(), divisor = input.nextInt();
        if (divisor == 0) System.out.println("Divisor cannot be zero.");
        else { int[] result = findRemainderAndQuotient(number, divisor); System.out.println("Quotient = " + result[0] + ", Remainder = " + result[1]); }
        input.close();
    }
}
