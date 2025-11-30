import java.util.Scanner;

/**
 * Write a description of class Gpatograde here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class GPAToGrade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float gpa;

        System.out.print("Enter GPA (0.0 - 4.0): ");
        gpa = sc.nextFloat();

        // Validate GPA
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Incorrect GPA! Please enter a value between 0.0 and 4.0.");
            return;
        }

        String grade;

        // GPA to Grade Conversion
        if (gpa >= 3.6) {
            grade = "A";
        } else if (gpa >= 3.0) {
            grade = "B";
        } else if (gpa >= 2.0) {
            grade = "C";
        } else if (gpa >= 1.0) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("Grade = " + grade);
    }
}