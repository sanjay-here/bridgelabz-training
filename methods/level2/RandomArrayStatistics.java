import java.util.Scanner;
public class RandomArrayStatistics {
    // Generate an array of random four-digit integers.
    public static int[] generate4DigitRandomArray(int size) { int[] numbers = new int[size]; for (int i = 0; i < size; i++) numbers[i] = (int) (Math.random() * 9000) + 1000; return numbers; }
    // Return average, minimum, and maximum in that order.
    public static double[] findAverageMinMax(int[] numbers) { double sum = 0; int minimum = Integer.MAX_VALUE, maximum = Integer.MIN_VALUE; for (int number : numbers) { sum += number; minimum = Math.min(minimum, number); maximum = Math.max(maximum, number); } return new double[]{sum / numbers.length, minimum, maximum}; }
    public static void main(String[] args) {
        int arraySize = 5; int[] numbers = generate4DigitRandomArray(arraySize); double[] statistics = findAverageMinMax(numbers);
        System.out.print("Generated values: "); for (int number : numbers) System.out.print(number + " ");
        System.out.printf("%nAverage = %.2f%nMinimum = %.0f%nMaximum = %.0f%n", statistics[0], statistics[1], statistics[2]);
    }
}
