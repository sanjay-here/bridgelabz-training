// Define the class that calculates profit and profit percentage.
public class ProfitCalculation {
    // Start the program execution.
    public static void main(String[] args) {
        // Store the cost price given in the question.
        double costPrice = 129;
        // Store the selling price given in the question.
        double sellingPrice = 191;
        // Calculate profit by subtracting cost price from selling price.
        double profit = sellingPrice - costPrice;
        // Calculate profit percentage using profit divided by cost price times 100.
        double profitPercentage = (profit / costPrice) * 100;
        // Display cost price, selling price, profit, and profit percentage in one statement.
        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                + "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}
