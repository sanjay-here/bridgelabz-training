// Define the class that distributes pens equally among students.
public class PenDistribution {
    // Start the program execution.
    public static void main(String[] args) {
        // Store the total number of pens given in the question.
        int totalPens = 14;
        // Store the number of students given in the question.
        int numberOfStudents = 3;
        // Use integer division to find the number of pens each student receives.
        int pensPerStudent = totalPens / numberOfStudents;
        // Use the modulus operator to find the pens left undistributed.
        int remainingPens = totalPens % numberOfStudents;
        // Display the pens received by each student and the remaining pens.
        System.out.println("The Pen Per Student is " + pensPerStudent
                + " and the remaining pen not distributed is " + remainingPens);
    }
}
