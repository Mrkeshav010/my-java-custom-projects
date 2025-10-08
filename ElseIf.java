// Write a java program to  check wether a given marks which  Grade using ElisIf //
import java.util.Scanner; // java util package //
public class ElseIf // class name //
{ // Start Bracket //
 public static void main(String[]args) // main method //
 { // start class //
   Scanner sc = new Scanner (System.in); // Referance Variable //
   { // Start Bracket //
    System.out.println("Enter a fast number "); // output display //
    int marks = sc.nextInt(); // user input //
    if( marks >= 90)  // condition:1 for Grade //
    { // start Bracket //
        System.err.println("A+"); // output display //
    } // close Bracket //
    else if(marks >=75)   // condition:2 //
    { // start Bracket //
        System.err.println("Grade: A "); // output display //
    } // close Bracket //
    else if(marks>=60)   // condition:2 //
    { // start Bracket //
        System.err.println("Grade: B+ "); // output display //
    } // close Bracket //
    else if(marks>=50)   // condition:2 //
    { // start Bracket //
        System.err.println("Grade: B"); // output display //
    } // close Bracket //
    else if(marks>=35)   // condition:2 //
    { // start Bracket //
        System.err.println("Grade: C"); // output display //
    } // close Bracket //
    else //  if condition is not True then do this //
    { // start Bracket //
        System.err.println("Fail "); // output display //
    } // close Bracket //
} // close Bracket //
 } // close Bracket //
} // close Bracket //
 

