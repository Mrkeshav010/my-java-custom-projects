//Write a java Prrogram to find the Aera of Triangle //
import java.util.Scanner; // java .util package //
public class Aeraoftriangle // class name //
{ // start Bracket //
 public static void main (String[]argaStrings) // Main method //
 { // Start Bracket //
    Scanner sc =  new Scanner(System.in);// Referance variable //
    System.out.println("enter your Base"); //Output Display //
    double Base = sc.nextDouble(); //user input //
    System.out.println("Enter your Hight");// output display //
    double  Hight = sc.nextDouble(); // user input //
    double Result = 0.5*Base*Hight; // formula of find the aerac of tisngle //
    System.out.println("The Aera of Triangle"+ Result); // output display //
}   // close bracket  //
} // close bracket //
