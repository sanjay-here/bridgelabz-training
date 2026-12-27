import java.util.Scanner;
public class StudentVoteChecker {
    // Return true only for a valid age of at least eighteen.
    public static boolean canStudentVote(int age) { return age >= 18; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); int[] ages = new int[10];
        for (int index = 0; index < ages.length; index++) { System.out.print("Enter age of student " + (index + 1) + ": "); ages[index] = input.nextInt(); }
        for (int index = 0; index < ages.length; index++) System.out.println("Student " + (index + 1) + (canStudentVote(ages[index]) ? " can vote." : " cannot vote."));
        input.close();
    }
}
