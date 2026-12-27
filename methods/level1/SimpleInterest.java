import java.util.Scanner;
public class SimpleInterest {
    // Calculate simple interest from principal, rate, and time.
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        double simpleInterest = principal * rate * time / 100.0;
        return simpleInterest;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal: "); double principal = input.nextDouble();
        System.out.print("Enter rate: "); double rate = input.nextDouble();
        System.out.print("Enter time in years: "); double time = input.nextDouble();
        double simpleInterest = calculateSimpleInterest(principal, rate, time);
        System.out.printf("The Simple Interest is %.2f for Principal %.2f, Rate %.2f and Time %.2f%n", simpleInterest, principal, rate, time);
        input.close();
    }
}
