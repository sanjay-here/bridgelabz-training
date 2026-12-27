import java.util.Scanner;
public class UnitConverterDistanceTwo {
    public static double convertYardsToFeet(double yards) { double yardsToFeet = 3.0; return yards * yardsToFeet; }
    public static double convertFeetToYards(double feet) { double feetToYards = 0.333333; return feet * feetToYards; }
    public static double convertMetersToInches(double meters) { double metersToInches = 39.3701; return meters * metersToInches; }
    public static double convertInchesToMeters(double inches) { double inchesToMeters = 0.0254; return inches * inchesToMeters; }
    public static double convertInchesToCentimeters(double inches) { double inchesToCentimeters = 2.54; return inches * inchesToCentimeters; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter yards, feet, meters, and inches: ");
        double yards = input.nextDouble(), feet = input.nextDouble(), meters = input.nextDouble(), inches = input.nextDouble();
        System.out.printf("Yards to feet = %.4f%nFeet to yards = %.4f%nMeters to inches = %.4f%nInches to meters = %.4f%nInches to cm = %.4f%n", convertYardsToFeet(yards), convertFeetToYards(feet), convertMetersToInches(meters), convertInchesToMeters(inches), convertInchesToCentimeters(inches));
        input.close();
    }
}
