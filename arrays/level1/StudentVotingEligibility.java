import java.util.Scanner;

public class StudentVotingEligibility {
    public static void main(String[] args) {
        // Create an array to store the ages of ten students.
        int[] ages = new int[10];
        Scanner input = new Scanner(System.in);

        // Read the age of every student.
        for (int index = 0; index < ages.length; index++) {
            System.out.print("Enter age of student " + (index + 1) + ": ");
            ages[index] = input.nextInt();
        }

        // Validate each age and display the student's voting eligibility.
        for (int index = 0; index < ages.length; index++) {
            int age = ages[index];
            if (age < 0) {
                System.out.println("Invalid age: " + age);
            } else if (age >= 18) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age + " cannot vote.");
            }
        }
        input.close();
    }
}