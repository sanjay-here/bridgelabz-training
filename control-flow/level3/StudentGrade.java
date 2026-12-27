import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        // Read marks for Physics, Chemistry, and Mathematics.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Physics, Chemistry, and Mathematics marks (out of 100): ");
        double physics = input.nextDouble();
        double chemistry = input.nextDouble();
        double mathematics = input.nextDouble();

        // Validate marks before calculating the average.
        if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100
                || mathematics < 0 || mathematics > 100) {
            System.out.println("Marks must be between 0 and 100.");
        } else {
            // Calculate the average percentage across the three subjects.
            double average = (physics + chemistry + mathematics) / 3.0;
            String grade;
            String remarks;

            // Assign the grade and remarks using the table on page four of the PDF.
            if (average >= 80) {
                grade = "A";
                remarks = "Level 4, above agency-normalized standards";
            } else if (average >= 70) {
                grade = "B";
                remarks = "Level 3, at agency-normalized standards";
            } else if (average >= 60) {
                grade = "C";
                remarks = "Level 2, below, but approaching agency-normalized standards";
            } else if (average >= 50) {
                grade = "D";
                remarks = "Level 1, well below agency-normalized standards";
            } else if (average >= 40) {
                grade = "E";
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = "R";
                remarks = "Remedial standards";
            }

            // Display the average, grade, and corresponding remarks.
            System.out.printf("Average Mark: %.2f%%%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }
        input.close();
    }
}