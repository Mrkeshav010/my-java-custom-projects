 // Write a  java Program to check the given number is  Alphabet or not //
import java.util.Scanner;// java util package //
public class CheckAlphabet // class name //
{ // start Bracket //
public static void main(String[] args) // main method //
{ // Start Bracket //
Scanner sc = new Scanner(System.in); // Referance  Variable //
System.err.println("Enter your  any type charater ");// OutputDisply //
char ch = sc.next().charAt(0); // user input //
if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')) // condition  for find the Alphabet //
{ // start Bracket //
 System.out.println("This is a Alphabet"); //Output Display //
} // close Bracket //
else //  if condition is not True then do this //
{  // start Bracket //
    System.out.println("This is Not a Alphabet");
} // close Bracket //
}    // close Bracket //
} // close Bracket //
