import java.util.Scanner;
public class TrigonometricFunctions {
    // Return sine, cosine, and tangent after converting degrees to radians.
    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        return new double[]{Math.sin(radians), Math.cos(radians), Math.tan(radians)};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter angle in degrees: "); double angle = input.nextDouble();
        double[] values = calculateTrigonometricFunctions(angle);
        System.out.printf("Sine = %.6f%nCosine = %.6f%nTangent = %.6f%n", values[0], values[1], values[2]);
        input.close();
    }
}
