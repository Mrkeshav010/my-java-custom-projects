 // Write a java program to wether given Year is leap Year or Not //
import java.util.Scanner; // java util package //
public class LeapYear  // class name //
{ // Start Barcket //
public static void main(String[] args)  // Main Method //
{  //Start Bracket //
Scanner sc = new Scanner(System.in); // Referance Variable //
System.err.println("Enetr your Year ");  // Output Display //
int Year = sc.nextInt(); // user input //
if((Year%4==0)&&(Year/100!=0)) //condition for leap year //
{ // Start Bracket //
    System.err.println(Year +" is the Leap Year"); // ooutput display //
} // close Bracket //
else if (Year/400==0) // condition :2 //
{ // Start Bracket //
    System.err.println(Year + "is a leap year");
}  // close Bracket //
else //  if condition is not True then do this //
{ // Start Bracket //
    System.err.println(Year+"is not a leap Year");
}  // close Bracket //
}      // close Bracket //
}  // close Bracket //

