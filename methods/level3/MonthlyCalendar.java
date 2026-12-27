import java.util.Scanner;
public class MonthlyCalendar {
    private static final String[] MONTH_NAMES = {"January","February","March","April","May","June","July","August","September","October","November","December"};
    private static final int[] MONTH_DAYS = {31,28,31,30,31,30,31,31,30,31,30,31};
    public static boolean isLeapYear(int year) { return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0); }
    public static String getMonthName(int month) { return MONTH_NAMES[month - 1]; }
    public static int getDaysInMonth(int month, int year) { return month == 2 && isLeapYear(year) ? 29 : MONTH_DAYS[month - 1]; }
    public static int getFirstDay(int month, int year) { int y0 = year - (14 - month) / 12; int x = y0 + y0 / 4 - y0 / 100 + y0 / 400; int m0 = month + 12 * ((14 - month) / 12) - 2; return (1 + x + 31 * m0 / 12) % 7; }
    public static void displayCalendar(int month, int year) { int firstDay = getFirstDay(month, year), days = getDaysInMonth(month, year); System.out.println("     " + getMonthName(month) + " " + year); System.out.println("Sun Mon Tue Wed Thu Fri Sat"); for (int i = 0; i < firstDay; i++) System.out.print("    "); for (int day = 1; day <= days; day++) { System.out.printf("%3d ", day); if ((firstDay + day) % 7 == 0) System.out.println(); } System.out.println(); }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter month and year: "); int month = input.nextInt(), year = input.nextInt(); if (month < 1 || month > 12 || year < 1) System.out.println("Invalid month or year."); else displayCalendar(month, year); input.close(); }
}
