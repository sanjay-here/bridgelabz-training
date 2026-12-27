// Define the class that calculates Sam's average PCM marks.
public class AverageMarks {
    // Start the program execution.
    public static void main(String[] args) {
        // Store Sam's Maths mark from the question.
        int mathsMarks = 94;
        // Store Sam's Physics mark from the question.
        int physicsMarks = 95;
        // Store Sam's Chemistry mark from the question.
        int chemistryMarks = 96;
        // Store the number of subjects used to calculate the average.
        int numberOfSubjects = 3;
        // Add the three marks and divide by the number of subjects.
        double averageMarks = (double) (mathsMarks + physicsMarks + chemistryMarks) / numberOfSubjects;
        // Display Sam's average mark in PCM.
        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}
