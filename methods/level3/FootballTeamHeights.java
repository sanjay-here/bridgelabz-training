public class FootballTeamHeights {
    public static int[] generateHeights() { int[] heights = new int[11]; for (int i = 0; i < heights.length; i++) heights[i] = 150 + (int) (Math.random() * 101); return heights; }
    public static int sumHeights(int[] heights) { int sum = 0; for (int height : heights) sum += height; return sum; }
    public static double meanHeight(int[] heights) { return (double) sumHeights(heights) / heights.length; }
    public static int shortestHeight(int[] heights) { int shortest = Integer.MAX_VALUE; for (int height : heights) shortest = Math.min(shortest, height); return shortest; }
    public static int tallestHeight(int[] heights) { int tallest = Integer.MIN_VALUE; for (int height : heights) tallest = Math.max(tallest, height); return tallest; }
    public static void main(String[] args) { int[] heights = generateHeights(); System.out.print("Player heights: "); for (int height : heights) System.out.print(height + " "); System.out.println("\nSum = " + sumHeights(heights)); System.out.println("Mean = " + meanHeight(heights)); System.out.println("Shortest = " + shortestHeight(heights)); System.out.println("Tallest = " + tallestHeight(heights)); }
}
