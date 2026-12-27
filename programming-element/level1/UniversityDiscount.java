// Define the class that calculates the discounted university fee.
public class UniversityDiscount {
    // Start the program execution.
    public static void main(String[] args) {
        // Store the course fee given in the question.
        double fee = 125000;
        // Store the discount percentage given in the question.
        double discountPercent = 10;
        // Calculate the discount amount from the fee.
        double discount = fee * discountPercent / 100;
        // Subtract the discount from the original fee to find the payable fee.
        double finalFee = fee - discount;
        // Display the discount amount and final discounted fee.
        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);
    }
}
