import java.util.Scanner;

/**
 * Write a description of class scenarioquestion here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scenarioquestion
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input section 
        System.out.println("Enter age group (child / adult / senior): ");
        String ageGroup = sc.next().toLowerCase();

        System.out.println("Enter movie language (nepali / hindi / english): ");
        String language = sc.next().toLowerCase();

        System.out.println("Are you a student? (yes / no): ");
        String isStudent = sc.next().toLowerCase();

        System.out.println("Is today a festival day? (yes / no): ");
        String isFestival = sc.next().toLowerCase();

        double price = 0;

        // Base price by age
        if (ageGroup.equals("child")) {
            price = 150;
        } else if (ageGroup.equals("adult")) {
            price = 250;
        } else if (ageGroup.equals("senior")) {
            price = 200;
        } else {
            System.out.println("Invalid age group!");
            return;
        }

        // Surcharge(extra) based on language
        if (language.equals("hindi")) {
            price += 50;
        } else if (language.equals("english")) {
            price += 100;
        } else if (!language.equals("nepali")) {
            System.out.println("Invalid language!");
            return;
        }

        // Student discount 20%
        if (isStudent.equals("yes")) {
            price = price - (price * 0.20);
        }

        // Festival discount 15%
        if (isFestival.equals("yes")) {
            price = price - (price * 0.15);
        }

        System.out.println("Final Ticket Price: Rs. " + price);
    }
}