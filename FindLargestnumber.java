// Write a Java Program to check whether given number is largest //
import java.util.Scanner; // java util Package //
public class FindLargestnumber // class name //
{ // start Bracket //
    public static void main(String[] args) // main method //
    { // Satrt bracket //
    Scanner sc = new Scanner(System.in); // Referance variable //
    System.err.println("Enter your 1st Number "); // output display //
    int num1 = sc.nextInt(); // Referance variable //
    System.err.println("Enter your 2nd Number "); // output display //
    int num2 = sc.nextInt(); // referance Variable //
    if(num1>=num2) // condition for find the lagest number //
    { // Start Bracket //
        System.err.println(num1 + "This  is Largest Number "); // output Display //
    } // close bracket //
    else //  if condition is not True then do this //
    { // Start Bracket //
        System.err.println(num2 + "This is largest Number "); // output display //
    } // close Bracket //
    } // close Bracket // 
} // close Baracket //

