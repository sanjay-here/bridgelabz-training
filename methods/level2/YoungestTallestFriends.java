import java.util.Scanner;
public class YoungestTallestFriends {
    public static int findYoungestIndex(int[] ages) { int youngest = 0; for (int i = 1; i < ages.length; i++) if (ages[i] < ages[youngest]) youngest = i; return youngest; }
    public static int findTallestIndex(double[] heights) { int tallest = 0; for (int i = 1; i < heights.length; i++) if (heights[i] > heights[tallest]) tallest = i; return tallest; }
    public static void main(String[] args) {
        String[] names = {"Amar", "Akbar", "Anthony"}; int[] ages = new int[3]; double[] heights = new double[3]; Scanner input = new Scanner(System.in);
        for (int i = 0; i < names.length; i++) { System.out.print("Enter age and height (cm) for " + names[i] + ": "); ages[i] = input.nextInt(); heights[i] = input.nextDouble(); }
        int youngest = findYoungestIndex(ages), tallest = findTallestIndex(heights);
        System.out.println("Youngest friend = " + names[youngest]); System.out.println("Tallest friend = " + names[tallest]); input.close();
    }
}
