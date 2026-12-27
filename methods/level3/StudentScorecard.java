import java.util.Scanner;
public class StudentScorecard {
    public static int[][] generateScores(int studentCount) { int[][] scores=new int[studentCount][3]; for(int i=0;i<studentCount;i++) for(int j=0;j<3;j++) scores[i][j]=10+(int)(Math.random()*90); return scores; }
    public static double[][] calculateResults(int[][] scores) { double[][] results=new double[scores.length][3]; for(int i=0;i<scores.length;i++){int total=scores[i][0]+scores[i][1]+scores[i][2]; double average=total/3.0,percentage=total/300.0*100; results[i][0]=Math.round(total*100.0)/100.0;results[i][1]=Math.round(average*100.0)/100.0;results[i][2]=Math.round(percentage*100.0)/100.0;} return results; }
    public static void displayScorecard(int[][] scores,double[][] results){System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");for(int i=0;i<scores.length;i++)System.out.printf("%d\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f%%%n",i+1,scores[i][0],scores[i][1],scores[i][2],results[i][0],results[i][1],results[i][2]);}
    public static void main(String[] args){Scanner input=new Scanner(System.in);System.out.print("Enter number of students: ");int count=input.nextInt();if(count<=0)System.out.println("Invalid count.");else{int[][] scores=generateScores(count);double[][] results=calculateResults(scores);displayScorecard(scores,results);}input.close();}
}
