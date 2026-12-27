public class SumOfDigitsSample {
    // Generate a random four-digit integer.
    public static int getFourDigitRandomNumber() { return (int) (Math.random() * 9000) + 1000; }
    // Count the digits in a positive integer.
    public static int countDigits(int number) { int count = 0; do { count++; number /= 10; } while (number > 0); return count; }
    // Return the digits in their original left-to-right order.
    public static int[] getDigits(int number, int count) { int[] digits = new int[count]; for (int i = count - 1; i >= 0; i--) { digits[i] = number % 10; number /= 10; } return digits; }
    // Calculate the sum of an integer array.
    public static int sumArray(int[] values) { int sum = 0; for (int value : values) sum += value; return sum; }
    public static void main(String[] args) {
        int number = getFourDigitRandomNumber();
        int count = countDigits(number);
        int[] digits = getDigits(number, count);
        int sum = sumArray(digits);
        System.out.println("Random number = " + number);
        System.out.println("Sum of digits = " + sum);
    }
}
