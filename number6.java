import java.util.Scanner;

/**
 * Write a description of class number6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class number6
{     public static void main (String[] args){ 
        Scanner sc = new Scanner(System.in);

        float mp, sp;
        char category;
        float discount = 0;

        System.out.print("Enter marked price: ");
        mp = sc.nextFloat();

        System.out.print("Enter category (A/B/C/D): ");
        category = sc.next().charAt(0);

        //checking category
        if(category == 'A' || category == 'a') {
            discount = 60;
        } else if(category == 'B' || category == 'b') {
            discount = 40;
        } else if(category == 'C' || category == 'c') {
            discount = 20;
        } else if(category == 'D' || category == 'd') {
            discount = 10;
        } else {
            System.out.println("Invalid category!");
            return;
        }

        // selling price formula: SP = MP - (MP * discount / 100)
        sp = mp - (mp * discount / 100);

        System.out.println("Selling Price = " + sp);
    }
}