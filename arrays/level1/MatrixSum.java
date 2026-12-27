import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {
        // Create a Scanner to read matrix dimensions and elements.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate dimensions before creating the matrix.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Rows and columns must be positive.");
            input.close();
            return;
        }

        // Create a matrix using the dimensions entered by the user.
        int[][] matrix = new int[rows][columns];

        // Read every matrix element using nested loops.
        System.out.println("Enter the matrix elements:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = input.nextInt();
            }
        }

        // Display the matrix and calculate the sum of its elements.
        int sum = 0;
        System.out.println("The matrix is:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print(matrix[row][column] + " ");
                sum += matrix[row][column];
            }
            System.out.println();
        }

        // Display the sum of all matrix elements.
        System.out.println("Sum of matrix elements = " + sum);
        input.close();
    }
}