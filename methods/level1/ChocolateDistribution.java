import java.util.Scanner;
public class ChocolateDistribution {
    // Return chocolates per child at index zero and remaining chocolates at index one.
    public static int[] distributeChocolates(int numberOfChocolates, int numberOfChildren) {
        return new int[]{numberOfChocolates / numberOfChildren, numberOfChocolates % numberOfChildren};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of chocolates and children: ");
        int numberOfChocolates = input.nextInt(), numberOfChildren = input.nextInt();
        if (numberOfChocolates < 0 || numberOfChildren <= 0) System.out.println("Invalid input.");
        else { int[] result = distributeChocolates(numberOfChocolates, numberOfChildren); System.out.println("Each child gets " + result[0] + "; remaining = " + result[1]); }
        input.close();
    }
}
