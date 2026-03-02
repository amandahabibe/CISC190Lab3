
/**
 * VALID DATE DESCRIPTION:
 * This program will let a user know if their input date in mm/dd/yyyy format is a valid date
 * or not. Scanner class will be imported to read keyboard input. Variables will 
 * be declared - integer type for month, day, and year and String type for temp and output.
 * temp represents a temporary String object for the year value that will eventually be
 * converted to an integer. Boolean expressions and flags will be used in conjunction with
 * if and if-else-if statements. A switch statement will be used for the months.
 * The program will let the user know if a date is valid or invalid and if invalid, will let
 * the user know why.
 *
 * @author Amanda Habibe, habibeamanda@gmail.com
 * @version 1.0
 * @since 03.01.2026
 */

import java.util.Scanner;

public class ValidDate
{
    public static void main (String[] args)
    {
        //Variables 

        int month, day, year;
        String temp, output; //temp is temporary String object

        //Input 

        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/"); // compiler reads up to '/' marks. They are now considered 
        // the delimiter with this command as opposed to a space.

        System.out.print("Please enter a date in mm/dd/yyyy format: ");

        month = keyboard.nextInt(); //read up to first slash

        day = keyboard.nextInt(); //read up to next slash  

        //temp = keyboard.nextLine(); //--> creates String, example: "/2025"
        //1.Can't use keyboard.next need to use .nextLine -->
        //because there is no delimiter to end at for .next() ! 
        //.next() reads up to the first delimiter.
        //On the other hand, nextLine reads to end of line 
        //and returns String value. 
        //2.However, now cursor is at  -->/yyyy and String value will
        //be the year WITH the slash included.
        //How to fix? 
        //| | | |
        //v v v v
        temp = keyboard.nextLine().substring(1); // uses substring index feature to start at 
        //1 (instead of 0). Will read and return 2025.
        year = Integer.parseInt(temp); // converting temp varible into an integer! 

        //Operations

        boolean isValid=false; // input of date needs to be proven true, not automatically
        // assumed to be true or correct.
        //isValid flag.
        output = ""; // blank output

        if (day < 1)
            output = "Can't have less than 1 day in a month!";

        else if (day > 31)
            output = "Can't have more than 31 days in a month!";

        else
        {
            switch(month){ //31-day months here 
                case 1: //1 meaning january as 1st month, 3 meaning march as 3rd, etc.
                case 3:
                case 5:
                case 7:
                case 8: //could line all these up one after the other as well - why? |
                case 10: //                                                          v
                case 12:
                    isValid=true; 
                    break;  // Because break statement not applied after each case.
                    //Break applied here at end of all applicable cases.
                    
                case 4: case 6: case 9: case 11: //30-day months cases
                    if (day<=30) //narrowing down now to under 30 days
                        isValid=true;
                    else
                        output = "Can't have 31 days in this month!";
                    break;
                
                case 2: //the month of February, which has 29 days in a Leap Year and  
                        //28 days otherwise.
                    boolean isLeapYear = false; //creating new flag. 
                        if (year%400==0 || (year%4==0 && !(year%100==0)))
                        //Above statement is saying, from left to right:
                        //If the year is divisible by 400 (remainder equals 0, no
                        //leftovers) *--> it's a leap year. <--*
                        //OR 
                        //The year is divisble by 4 AND the year is not divisble by 100
                        //*--> it's a leap year<--*
                            isLeapYear=true;
                        if (isLeapYear) {
                            if (day<=29) //leap years have 29 days in a month MAX
                                isValid = true;
                            else
                                output = "Can't have more than 29 days in a leap year!)";  
                        }
                        
                        else{
                            if (day<=28)
                                isValid=true;
                            else
                                output = "Can't have more than 28 days in a non-leap year!";
                        }
                        break;
                        default: //if month is not from 1-12
                            output = "Months must be between 1 and 12!";            
            } // Switch end. 
        } // end of trailing else from if-else-if expressions.
        
        if (isValid)
            System.out.println(month + "/" + day + "/" + year + " is a valid date!");
        else
            System.out.println(month + "/" + day + "/" + year + " is NOT a valid date! " + 
            output); //finally where output comes into play Tells reason why it is not valid. 
            
    }

}