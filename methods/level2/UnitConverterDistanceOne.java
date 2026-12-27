import java.util.Scanner;
public class UnitConverterDistanceOne {
    public static double convertKmToMiles(double km) { double kmToMiles = 0.621371; return km * kmToMiles; }
    public static double convertMilesToKm(double miles) { double milesToKm = 1.60934; return miles * milesToKm; }
    public static double convertMetersToFeet(double meters) { double metersToFeet = 3.28084; return meters * metersToFeet; }
    public static double convertFeetToMeters(double feet) { double feetToMeters = 0.3048; return feet * feetToMeters; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter km, miles, meters, and feet: ");
        double km = input.nextDouble(), miles = input.nextDouble(), meters = input.nextDouble(), feet = input.nextDouble();
        System.out.printf("Km to miles = %.4f%nMiles to km = %.4f%nMeters to feet = %.4f%nFeet to meters = %.4f%n", convertKmToMiles(km), convertMilesToKm(miles), convertMetersToFeet(meters), convertFeetToMeters(feet));
        input.close();
    }
}
