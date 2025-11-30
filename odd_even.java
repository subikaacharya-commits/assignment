import java.util.Scanner;

/**
 * Write a description of class odd_even here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class odd_even
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Checking even or odd using modulus
        if (num % 2 == 0) {
            System.out.println(num + " is EVEN.");
        } else {
            System.out.println(num + " is ODD.");
        }
    }
}
