
/**
 * Write a description of class threeor5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class threeor5
{
    public static void main(String[]args){
        int number =10;
        
        if (number % 3==0)
        {
            if(number % 5==0 )
            {
                System.out.println("Divisible by both 3 and 5");
            }
            else
            {
              System.out.println("Divisible by 3 but not by 5"); 
            }
        }
        else 
        { 
            if(number % 5==0)
            {
                System.out.println("Not divisible by 3 but divisible by 5");
            }
            else
            { 
                System.out.println("Divisible by 3 but not by 5");
            }
}}}