import java.util.Scanner;

/**
 * Write a description of class Number_11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Number_11
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your annual income: ");
        double income = sc.nextDouble();

        double tax = 0;

        // Tax calculation
        if (income <= 500000) {
            tax = income * 0.01;   // 1%
        } 
        else if (income <= 700000) {
            tax = 5000 + (income - 500000) * 0.10; // 10%  above 5,00,000
        } 
        else if (income <= 1000000) {
            tax = 5000 + 20000 + (income - 700000) * 0.20; // 20% above 7,00,000
        } 
        else if (income <= 2000000) {
            tax = 5000 + 20000 + 60000 + (income - 1000000) * 0.30; // 30% above 10,00,000
        } 
        else if (income <= 5000000) {
            tax = 5000 + 20000 + 60000 + 300000 + (income - 2000000) * 0.36; // 36% above 20,00,000
        } 
        else {
            tax = 5000 + 20000 + 60000 + 300000 + 1080000 + (income - 5000000) * 0.39; // 39% above 50,00,000
        }
        //2nd else if; 1st 500000=1% == 5000 ( case 1)
        // next 200000 (500000-700000)=10% == 20,000 ;
        // fixed tax= 20,000+5000 = 25,000.
        System.out.println("Your total tax payable is: NPR " + tax);
    }
}