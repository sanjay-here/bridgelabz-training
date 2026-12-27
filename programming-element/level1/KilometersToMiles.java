// Define the class that converts kilometers to miles.
public class KilometersToMiles {
    // Start the program execution.
    public static void main(String[] args) {
        // Store the distance in kilometers given in the question.
        double kilometers = 10.8;
        // Store the conversion value: one mile is 1.6 kilometers.
        double kilometersPerMile = 1.6;
        // Convert kilometers to miles by dividing by the conversion value.
        double miles = kilometers / kilometersPerMile;
        // Display the original distance and its equivalent in miles.
        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
