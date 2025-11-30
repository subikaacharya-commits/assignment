import java.util.Scanner;

/**
 * Write a description of class jojo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jojo
{    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's marks: ");
        int marks = sc.nextInt();

        // Passing criteria
        int passMark = 40;
        if (marks >= passMark) {
            System.out.println("The student has PASSED.");
        } else {
            System.out.println("The student has FAILED.");
      }
}
}

        