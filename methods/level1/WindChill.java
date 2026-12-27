import java.util.Scanner;
public class WindChill {
    // Calculate wind chill using the supplied temperature and wind speed.
    public static double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature (F) and wind speed (mph): ");
        double temperature = input.nextDouble(), windSpeed = input.nextDouble();
        if (temperature > 50 || windSpeed < 0 || windSpeed > 120) System.out.println("Input is outside the formula's valid range.");
        else { double windChill = calculateWindChill(temperature, windSpeed); System.out.printf("Wind chill = %.2f%n", windChill); }
        input.close();
    }
}
