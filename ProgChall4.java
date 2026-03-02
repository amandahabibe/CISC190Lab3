
/**
 * Programming Challenge 4 takes 3 exam scores from the user and calculates the average
 * score among the three and the corresponding letter grade. 
 *
 * @author Amanda Habibe, habibeamanda@gmail.com
 * @version 1.0
 * @since 03.01.2026
 */
import java.util.Scanner;

public class ProgChall4
{
    public static void main(String[] args){
    
        Scanner keyboard = new Scanner(System.in);
        int exam1, exam2, exam3; // exam1,2,3 represent scores, will be whole values
                                 // so int is used.
        double avgScore; //will need to be double as avg may have decimals
        
        char grade; // will be used for letter grade received
        
        System.out.print("Enter Exam 1 score: ");
        exam1=keyboard.nextInt(); 
        
        System.out.print("Enter Exam 2 score: ");
        exam2=keyboard.nextInt();
        
        System.out.print("Enter Exam 3 score: ");
        exam3=keyboard.nextInt();
        
        avgScore=(double)(exam1+exam2+exam3)/3;
        
        //System.out.printf("With a average score of %.1f\n", avgScore); //format specifier
                                                                       // to the .1 place;
                                                                       // f for float
                                                                       //or double numbers
        //if (avgScore<0 || avgScore>100)
            //System.out.print("Invalid scores input."); // one safeguard here but 
                                                       // would be best to put some sort of
                                                       // safeguard on scores during input.
        
        //else 
        
        //{
        
            if(avgScore>=90) 
                grade = 'A';
           
            else if (avgScore>=80) // no && operators needed for upper limits because
                grade = 'B';       //because if-else-if will execute true statement
                               // and skip the rest
            else if (avgScore>=70)
                grade = 'C';
          
            else if (avgScore>=60) 
                grade = 'D'; 
        
            else
                grade = 'F';
          
  
            System.out.printf("With an average score of %.1f\n", avgScore);
            System.out.printf("Your grade is: %c", grade); //doing these statements here at
                                                        //the end saves a lot of time typing 
                                                        //instead of doing after every 
                                                        //statement in if-else-if
                                                        //expression.
            
        }
        
        
        
    }
    
    