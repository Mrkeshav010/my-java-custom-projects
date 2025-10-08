// Write a Program to use userinput for given Age is Eligible or not for Voting //
import java.util.Scanner;// java util package //
public class IFStatement // Class name //
{ // Start Bracket //
 public static void main(String[] args) // Main Method //
 { // Start Bracket //
 Scanner sc = new Scanner(System.in); // Refeance variable //
 System.err.println("enter your age "); // Output Display //
 int Age = sc.nextInt(); // user input //
 if(Age>=18) // condition //
 { // Start Bracket //
   System.err.println("You are Eligible For Voting BROO"); // output Displayl//
 } //close Bracket //
 else  //  if condition is not True then do this //
 { // Start Bracket //
    System.err.println("Sorry BROO You are not Eligible for voting "); // OutPut Display //
 }   //close Bracket //
 }    //close Bracket //
}  //close Bracket //
