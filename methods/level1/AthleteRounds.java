import java.util.Scanner;
public class AthleteRounds {
    // Calculate the complete rounds needed to cover the target distance.
    public static int calculateRounds(double sideOne, double sideTwo, double sideThree, double targetDistance) {
        double perimeter = sideOne + sideTwo + sideThree;
        return (int) Math.ceil(targetDistance / perimeter);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three triangle sides in metres: ");
        double sideOne = input.nextDouble(), sideTwo = input.nextDouble(), sideThree = input.nextDouble();
        double targetDistance = 5000.0;
        if (sideOne <= 0 || sideTwo <= 0 || sideThree <= 0 || sideOne + sideTwo <= sideThree || sideOne + sideThree <= sideTwo || sideTwo + sideThree <= sideOne) {
            System.out.println("Invalid triangle sides.");
        } else { int rounds = calculateRounds(sideOne, sideTwo, sideThree, targetDistance); System.out.println("Rounds required = " + rounds); }
        input.close();
    }
}
