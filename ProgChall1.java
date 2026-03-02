
/**
 * Progress Challenge 1:
 * This is a program that asks the user to enter a number from 
 * 1 through 3. If within range, a Roman numeral version of the number will
 * be the output.
 * If outside this range, an error message should be displayed. 
 * A switch expression will be used here. The variable x will represent the user input
 * and switch expression will execute case that applies. If a non-valid number is entered,
 * the default case will execute with error message.
 *
 * @author Amanda Habibe
 * @version 1.0
 * @since 03.01.2026
 */

import java.util.Scanner;

public class ProgChall1{
    public static void main (String[] args){

        int x;  // declaring an integer variable called x for future input

        Scanner keyboard = new Scanner(System.in); //created Scanner object to get input

        System.out.print("Enter a number from 1 through 3: "); // try with just print later 
                                                                //to see what happens. 
        x = keyboard.nextInt(); // to be used for switch

        switch(x) {
            case 1: // if x = 1
                System.out.println("1 in Roman Numerals is I");
                break; //need break or else will perform until break command or default
            case 2: // if x=2
                System.out.println("2 in Roman Numerals is II");
                break;
            case 3: // if x=3
                System.out.println("3 in Roman Numerals is III");
                break;
            default: //if x does not equal any of these values, meaning the user input
                     // a value other than 1, 2, or 3
                System.out.println("Error! " + x + " is not a valid number. Number " +
                "entered must be from 1 to 3.");
                break; //no break technically needed for default statement but
                       //considered proper
        }


    }
}