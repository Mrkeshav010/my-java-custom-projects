// Write a java program to Create a Calculater  in use to user input //
import java.util.Scanner;// java util package //
public class Calculator // class name //
{ // Start Bracket //
    public static void main(String[] args) // main method //
    { // Start Bracket//
        Scanner sc = new Scanner(System.in); // Referance variable //
        System.out.println("Enter your First Number: ");// output Display //
        double num1 = sc.nextDouble(); // user input //
        System.out.println("Enter your Second Number: "); // output Display //
        double num2 = sc.nextDouble(); // user input //
        System.out.println("Enter your Symbol (+, -, *, /, %): "); // output Display //
        char symbol = sc.next().charAt(0);  // user input //
        if (symbol == '+')  // condition for Addition //
        { // Start Bracket//
            System.out.println("Result: " + (num1 + num2)); // output Display //
        } // Close Bracket //
        else if (symbol == '-') // condition for Subtraction//
        { // Start Bracket//
            System.out.println("Result: " + (num1 - num2)); // output Display //
        } // Close Bracket //
        else if (symbol == '*') // condition for Multiplication //
        { // Start Bracket//
            System.out.println("Result: " + (num1 * num2));  // output Display //
        } // Close Bracket //
        else if (symbol == '/') // condition for Division  //
        { // Start Bracket//
            System.out.println("Result: " + (num1 / num2)); // output Display //
        } // Close Bracket //
        else if (symbol == '%') // condition for Percentage  //
        { // Start Bracket//
            double result = (num1 * num2) / 100; // user input //
            System.out.println(num2 + "% of " + num1 + " = " + result);  // output Display //
        } // Close Bracket //
        else //  if condition is not True then do this //
        { // Start Bracket//
            System.out.println("Invalid symbol entered!"); // output Display //
        } // Close Bracket //
    } // Close Bracket //
} // Close Bracket //
