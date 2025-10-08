    //  Write a java program  to use SWUTCH STATEMENT  to  Create a calculater //
import java .util.Scanner; // java util package  //
public class SwitchStatement // class name //
{ // Start  Bracket //
   public static void main(String[]args) // Main Method //
   { // Start  Bracket //
     Scanner sc = new Scanner(System.in); //Referance Variable //
     System.out.println("Enter your both Number "); //  out put display // 
     int num1= sc.nextInt(); // user input //                                   // Switch Statement is the Alternetive of elseif //
     int num2= sc.nextInt(); // user input //
     System.out.println("Enter your Symbol "); //  out put display //
     char symbol= sc.next().charAt(0); // user input //
     switch(symbol) // Switch to only Symbol //
     { // Start  Bracket //
        case '+': // for Addition //
        System.out.println(" The Result of Addition "+(num1+num2)); //  out put display //
        break; // Brack  the condition //
        case '-': // for Substraction//
        System.out.println(" The Result of Addition "+(num1-num2)); //  out put display //
        break; // Brack  the condition //
        case '*': // for multiplication //
        System.out.println(" The Result of Addition "+(num1*num2)); //  out put display //
        break; // Brack  the condition //
        case '/': // for division //
        System.out.println(" The Result of Addition "+(num1/num2)); //  out put display //
        break; // Brack  the condition //
        case '%': // for Percentage // 
        System.out.println(" The Result of Addition "+(num1%num2)); //  out put display //
        break; // Brack  the condition //
     } // close Bracket //
   } // close Bracket //
} // close Bracket //
