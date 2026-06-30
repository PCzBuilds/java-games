import java.util.Scanner;

    /**
    *
    * A simple, but NumberFool guessing game.
    *
    *@author PCzBuilds
    *
    * NumberFool v1.0
    */
public class NumberFool {

    public static void main (String[] args) {

    int no1 = 55;

    Scanner keyb;
    keyb = new Scanner(System.in);
    keyb.useDelimiter(System.lineSeparator() );

    System.out.println("Are you a fox or a fool? Guess the number up to a 100! ");
    no1 = keyb.nextInt();

        while (no1 != 55) {        // loops while the number is not 55    
            if (no1 < 55) {
               System.out.println("A fool in the Basement. Go upstairs! ");
        } else {
          System.out.println("A fool in the attic. Come downstairs! ");
        }
        
        
        System.out.println("Try again!");
         no1 = keyb.nextInt();   
        }

        System.out.println("Smart as a fox! You got it!");
    
    }
}
