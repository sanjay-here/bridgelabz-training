import java.util.Scanner;
public class EuclideanDistanceAndLine {
    public static double calculateDistance(double x1, double y1, double x2, double y2) { return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)); }
    public static double[] calculateLine(double x1, double y1, double x2, double y2) { if (x2 == x1) return new double[]{Double.POSITIVE_INFINITY, x1}; double slope = (y2 - y1) / (x2 - x1); double intercept = y1 - slope * x1; return new double[]{slope, intercept}; }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter x1 y1 x2 y2: "); double x1 = input.nextDouble(), y1 = input.nextDouble(), x2 = input.nextDouble(), y2 = input.nextDouble(); double distance = calculateDistance(x1, y1, x2, y2); double[] line = calculateLine(x1, y1, x2, y2); System.out.println("Distance = " + distance); if (Double.isInfinite(line[0])) System.out.println("Vertical line: x = " + line[1]); else System.out.println("Line: y = " + line[0] + "x + " + line[1]); input.close(); }
}
