public class SpringSeason {
    // Check whether a valid month and day fall in the spring season.
    public static boolean isSpringSeason(int month, int day) {
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month < 1 || month > 12 || day < 1 || day > daysInMonth[month - 1]) return false;
        return (month == 3 && day >= 20) || month == 4 || month == 5 || (month == 6 && day <= 20);
    }
    public static void main(String[] args) {
        if (args.length != 2) { System.out.println("Usage: java SpringSeason <month> <day>"); return; }
        int month = Integer.parseInt(args[0]), day = Integer.parseInt(args[1]);
        boolean spring = isSpringSeason(month, day);
        System.out.println(spring ? "Its a Spring Season" : "Not a Spring Season");
    }
}
