// Import Scanner to read the travel details from the user.
import java.util.Scanner;

// Define the class that calculates total travel distance and time through an intermediate city.
public class TravelComputation {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask for the traveler's name.
        System.out.print("Enter name: ");
        // Read the traveler's name, including spaces if present.
        String name = input.nextLine();
        // Ask for the starting city.
        System.out.print("Enter starting city: ");
        // Read the starting city name.
        String fromCity = input.nextLine();
        // Ask for the intermediate city.
        System.out.print("Enter via city: ");
        // Read the intermediate city name.
        String viaCity = input.nextLine();
        // Ask for the destination city.
        System.out.print("Enter destination city: ");
        // Read the destination city name.
        String toCity = input.nextLine();
        // Ask for the first leg distance in miles, as required by the Level 2 hint.
        System.out.print("Enter distance from starting city to via city in miles: ");
        // Read the first leg distance.
        double distanceFromToVia = input.nextDouble();
        // Ask for the second leg distance in miles.
        System.out.print("Enter distance from via city to destination in miles: ");
        // Read the second leg distance.
        double distanceViaToFinalCity = input.nextDouble();
        // Ask for the hours taken for the first leg.
        System.out.print("Enter hours taken for first leg: ");
        // Read the first leg hours.
        int hoursFromToVia = input.nextInt();
        // Ask for the minutes taken for the first leg.
        System.out.print("Enter minutes taken for first leg: ");
        // Read the first leg minutes.
        int minutesFromToVia = input.nextInt();
        // Ask for the hours taken for the second leg.
        System.out.print("Enter hours taken for second leg: ");
        // Read the second leg hours.
        int hoursViaToFinalCity = input.nextInt();
        // Ask for the minutes taken for the second leg.
        System.out.print("Enter minutes taken for second leg: ");
        // Read the second leg minutes.
        int minutesViaToFinalCity = input.nextInt();
        // Convert the first leg's hours and minutes into total minutes.
        int timeFromToVia = hoursFromToVia * 60 + minutesFromToVia;
        // Convert the second leg's hours and minutes into total minutes.
        int timeViaToFinalCity = hoursViaToFinalCity * 60 + minutesViaToFinalCity;
        // Add the two leg distances to calculate the total distance.
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        // Add the two leg times to calculate the total time in minutes.
        int totalTime = timeFromToVia + timeViaToFinalCity;
        // Display the complete travel details and calculated totals.
        System.out.println("The Total Distance travelled by " + name + " from " + fromCity
                + " to " + toCity + " via " + viaCity + " is " + totalDistance
                + " miles and the Total Time taken is " + totalTime + " minutes");
        // Close the Scanner after reading the input.
        input.close();
    }
}
