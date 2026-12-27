import java.util.Scanner;
public class NumberSign {
    // Return -1 for negative, 1 for positive, and 0 for zero.
    public static int checkNumberSign(int number) {
        if (number < 0) return -1;
        if (number > 0) return 1;
        return 0;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: "); int number = input.nextInt();
        int sign = checkNumberSign(number);
        if (sign < 0) System.out.println("Negative");
        else if (sign > 0) System.out.println("Positive");
        else System.out.println("Zero");
        input.close();
    }
}
