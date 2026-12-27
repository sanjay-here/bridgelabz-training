public class DayOfWeek {
    public static void main(String[] args) {
        // Read month, day, and year from the three command-line arguments.
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate basic month and day ranges before applying the given formula.
        if (month < 1 || month > 12 || day < 1 || day > 31) {
            System.out.println("Invalid date values.");
            return;
        }

        // Apply the Gregorian calendar formula printed on page seven of the PDF.
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int dayOfWeek = (day + x + (31 * m0) / 12) % 7;

        // Print the numeric day where Sunday is zero and Saturday is six.
        System.out.println("Day of week = " + dayOfWeek);
    }
}