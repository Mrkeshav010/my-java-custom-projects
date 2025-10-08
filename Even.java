 // Write a Program to check whether a given number number is even or not if it is even then squre the number //
import java.util.Scanner; // java util package //
public class Even // class name //
{ // Start Bracket //
 public static void main(String[] args) // main method //
 { // start  Bracket //
 Scanner sc = new Scanner(System.in);  // Referance variable // 
 System.err.println("Enter your Number "); // output Display //
 int num =sc .nextInt(); // user input //
 if (num%2==0) //condition //
 {  // Start Bracket //
    System.err.println(num*num); // output display with Squre the even number //
 } // Close Bracket //
 else    //  if condition is not True then do this //
 { // Start Bracket //
    System.err.println("This number is odd");
 } // Close Bracket //
 }  // Close Bracket //
} // Close Bracket //
