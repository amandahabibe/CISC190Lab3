
/**SORTING PROGRAM: 
 * 
 * This Sorting program takes 3 inputs from the user, 3 non-negative integers, and organizes 
 * them from lowest to highest value. The inputs are categorized into n1, n2, and n3 
 * and the program then classifies them into variables named low, med, and high depending
 * on where/when they satisfy the according Boolean expressions.
 * Nested if statements are used including if-else andif-else-if. System.out.printf is used
 * to display results. 
 *
 * @author Amanda Habibe
 * @version 1.0
 * @since 03.01.2026
 */
import java.util.Scanner;

public class Sorting
{
    public static void main (String[] args)
    {
    Scanner keyboard = new Scanner(System.in); // receive keyboard input for variables
     
    int n1, n2, n3, low, med, high;     // n1,n2,n3 will be the values input by user
                                        // low, med, high will be what program determines
    
    System.out.print("Enter first non-negative integer value: ");
    n1=keyboard.nextInt();
    
    System.out.print("Enter next non-negative integer value: ");
    n2=keyboard.nextInt();
    
    System.out.print("Enter final non-negative integer value: ");
    n3=keyboard.nextInt(); //now all 3 integers have been input to work with.
    
    if ((n1<n2) && (n1<n3)) //if n1 is lowest overall
    { 
        low = n1;
        if (n2<n3)      // scenario if n2 is middle value
        {
            med = n2;
            high= n3;
        }
        else  
        {           
            med = n3;   //otherwise, n3 is middle value
            high= n2;
        }
    }   
    
    else if ((n2<n1) && (n2<n3)) //if n2 is lowest overall
    {
        low = n2;
        if (n1<n3)    //scenario if n1 is middle value
        {
            med = n1;
            high= n3;
        }
        else  //otherwise, n3 is middle value
        {
            med = n3;
            high= n1;
        }
    }
    else // otherwise n3 is lowest overall
    {
        low = n3;
        if (n1<n2) // if n1 is middle value
        {
            med = n1; 
            high= n2;
        }
        else   //otherwise, n2 is middle value
        {
            med = n2;
            high= n1;
        }
    }
    System.out.printf("The numbers sorted from smallest to largest are: %d, %d, %d", low,
    med,high); //using printf because easier to format output in this case instead of 
               //print with concatenations 
    
    }
    
    
        
        
    }
        
    