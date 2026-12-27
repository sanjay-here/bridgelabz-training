import java.util.Scanner;

public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        // Read the ages and heights of Amar, Akbar, and Anthony.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        // Find the minimum age and maximum height.
        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        // Display the names of all friends matching those values.
        System.out.print("Youngest friend(s): ");
        if (amarAge == youngestAge) System.out.print("Amar ");
        if (akbarAge == youngestAge) System.out.print("Akbar ");
        if (anthonyAge == youngestAge) System.out.print("Anthony ");
        System.out.println();

        System.out.print("Tallest friend(s): ");
        if (amarHeight == tallestHeight) System.out.print("Amar ");
        if (akbarHeight == tallestHeight) System.out.print("Akbar ");
        if (anthonyHeight == tallestHeight) System.out.print("Anthony ");
        System.out.println();
        input.close();
    }
}