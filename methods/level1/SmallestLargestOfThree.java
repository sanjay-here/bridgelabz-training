import java.util.Scanner;
public class SmallestLargestOfThree {
    // Return the smallest value at index zero and largest at index one.
    public static int[] findSmallestAndLargest(int numberOne, int numberTwo, int numberThree) {
        int smallest = Math.min(numberOne, Math.min(numberTwo, numberThree));
        int largest = Math.max(numberOne, Math.max(numberTwo, numberThree));
        return new int[]{smallest, largest};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three integers: ");
        int numberOne = input.nextInt(), numberTwo = input.nextInt(), numberThree = input.nextInt();
        int[] result = findSmallestAndLargest(numberOne, numberTwo, numberThree);
        System.out.println("Smallest = " + result[0] + ", Largest = " + result[1]);
        input.close();
    }
}
