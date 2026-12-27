// Define the class that calculates Earth's volume in cubic kilometers and cubic miles.
public class EarthVolume {
    // Start the program execution.
    public static void main(String[] args) {
        // Store Earth's radius in kilometers as given in the question.
        double radiusInKilometers = 6378;
        // Store the kilometer-to-mile conversion value from the question.
        double kilometersPerMile = 1.6;
        // Store the mathematical constant pi.
        double pi = Math.PI;
        // Calculate Earth's volume in cubic kilometers using the sphere volume formula.
        double volumeInCubicKilometers = (4.0 / 3.0) * pi
                * radiusInKilometers * radiusInKilometers * radiusInKilometers;
        // Convert Earth's radius from kilometers to miles.
        double radiusInMiles = radiusInKilometers / kilometersPerMile;
        // Calculate Earth's volume in cubic miles using the converted radius.
        double volumeInCubicMiles = (4.0 / 3.0) * pi
                * radiusInMiles * radiusInMiles * radiusInMiles;
        // Display Earth's volume in both cubic kilometers and cubic miles.
        System.out.println("The volume of earth in cubic kilometers is " + volumeInCubicKilometers
                + " and cubic miles is " + volumeInCubicMiles);
    }
}
