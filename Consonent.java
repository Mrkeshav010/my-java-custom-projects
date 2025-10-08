 //writr a program to find the consonent word //
import java.util.Scanner; // java util package //
public class Consonent  // class name //
{ // Start Bracket //
public static void main(String[] args) // main method //
{ // start Bracket //
 Scanner sc = new Scanner(System.in); // Referance Variable //
 System.err.println("enter your Charater"); // Output Display //
 char ch = sc.next().charAt(0); // user input //
 if( ch >='a'&& ch <='z'||ch>='A'&& ch>='Z'||(ch!='A'&&ch!='E'&&ch!='I'&&ch!='O'&&ch!='U'&&ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'))
 { // Start Bracket //
    System.err.println("This is not a  consonent"); // output Display //
 } // close Bracket //
else //  if condition is not True then do this //
{ // Start Bracket //
    System.err.println("This is a consonent"); //output display //
} // close Bracket //
}    // close Bracket //
} // close Bracket //
