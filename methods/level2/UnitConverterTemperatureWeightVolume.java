import java.util.Scanner;
public class UnitConverterTemperatureWeightVolume {
    public static double convertFahrenheitToCelsius(double fahrenheit) { return (fahrenheit - 32) * 5.0 / 9.0; }
    public static double convertCelsiusToFahrenheit(double celsius) { return celsius * 9.0 / 5.0 + 32; }
    public static double convertPoundsToKilograms(double pounds) { double poundsToKilograms = 0.453592; return pounds * poundsToKilograms; }
    public static double convertKilogramsToPounds(double kilograms) { double kilogramsToPounds = 2.20462; return kilograms * kilogramsToPounds; }
    public static double convertGallonsToLiters(double gallons) { double gallonsToLiters = 3.78541; return gallons * gallonsToLiters; }
    public static double convertLitersToGallons(double liters) { double litersToGallons = 0.264172; return liters * litersToGallons; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter Fahrenheit, Celsius, pounds, kg, gallons, liters: ");
        double f = input.nextDouble(), c = input.nextDouble(), pounds = input.nextDouble(), kg = input.nextDouble(), gallons = input.nextDouble(), liters = input.nextDouble();
        System.out.printf("F to C = %.2f%nC to F = %.2f%nlb to kg = %.2f%nkg to lb = %.2f%ngal to L = %.2f%nL to gal = %.2f%n", convertFahrenheitToCelsius(f), convertCelsiusToFahrenheit(c), convertPoundsToKilograms(pounds), convertKilogramsToPounds(kg), convertGallonsToLiters(gallons), convertLitersToGallons(liters));
        input.close();
    }
}
