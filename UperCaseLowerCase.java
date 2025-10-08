//Write a  java program to  wherther given number is Uppercase and Lowercase //
import java.util.Scanner; // java util class //
public class UperCaseLowerCase // classs name //
{ // start Bracket //
public static void main(String[] args) // main method //
{ // start Bracket //
Scanner sc =new Scanner(System.in); //,Referance Variable // 
System.err.println("Enter your alphabet"); // output display //
char ch =sc.next().charAt(0); // user input //
if(ch >='A' && ch<='Z')// Condition for uppercase //
{ // Start Bracket //
    System.err.println("this is a upearcaser"); // Output display //
} // start barcket //
else //  if condition is not True then do this //
{ // start Bracket //
    System.err.println("This is lowercase");// ouput display //
} // close bracket //
} // close Bracket //
} // close Bracket //
