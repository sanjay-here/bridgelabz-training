import java.util.Scanner;

public class MatrixToOneDimensionalArray {
    public static void main(String[] args) {
        // Read the dimensions of the matrix.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate dimensions before allocating the arrays.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Rows and columns must be positive.");
            input.close();
            return;
        }

        // Create the two-dimensional matrix and a one-dimensional destination array.
        int[][] matrix = new int[rows][columns];
        int[] array = new int[rows * columns];

        // Read all values into the matrix.
        System.out.println("Enter matrix elements:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = input.nextInt();
            }
        }

        // Copy matrix elements into the one-dimensional array in row-major order.
        int index = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                array[index] = matrix[row][column];
                index++;
            }
        }

        // Display the flattened array.
        System.out.print("One-dimensional array: ");
        for (int position = 0; position < array.length; position++) {
            System.out.print(array[position] + " ");
        }
        System.out.println();
        input.close();
    }
}