import java.util.Scanner;
public class QuadraticEquation {
    // Return the real roots of a quadratic equation, or an empty array for no real roots.
    public static double[] findRoots(double a, double b, double c) {
        if (a == 0) return new double[0];
        double delta = Math.pow(b, 2) - 4 * a * c;
        if (delta < 0) return new double[0];
        if (delta == 0) return new double[]{-b / (2 * a)};
        double squareRoot = Math.sqrt(delta);
        return new double[]{(-b + squareRoot) / (2 * a), (-b - squareRoot) / (2 * a)};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter a, b, and c: "); double a = input.nextDouble(), b = input.nextDouble(), c = input.nextDouble();
        double[] roots = findRoots(a, b, c);
        if (a == 0) System.out.println("Coefficient a cannot be zero.");
        else if (roots.length == 0) System.out.println("No real roots.");
        else for (int i = 0; i < roots.length; i++) System.out.println("Root " + (i + 1) + " = " + roots[i]);
        input.close();
    }
}
