//This is AND Operater is used to relation in between given user values //
import java .util.Scanner;// java util package //
public class LogicalAndOperater // class main //
 { // start bracket //
    public static void main (String[]args) // main method //
    { // start bracket //
      Scanner sc =  new Scanner (System.in); // Refrance variable //
      System.out.println("Enter Your First Value "); // Output display //
      int num1 = sc.nextInt(); // user input //
      System.out.println("Enter Your Second Value "); // output display //      // LOGIC "AND" OPERATER //
      int num2 = sc.nextInt(); // user input //
      System.out.println("Enter Your Third Value "); //  output display //
      int num3 = sc.nextInt(); // user input //
      System.out.println("Enter Your Fourth Value "); // output display //
      int num4 = sc.nextInt(); // user input //
      if((num1>num2) && (num3>num4)) // condition (If any condition is TRUE then the result is TRUE)  //
      { // start barcket //
        System.out.println(" If any condition is TRUE then the result is TRUE "); //output display //
      } // close bracket //
      else //  if condition is not True then do this //
      { // start bracket //
        System.out.println("ERROR"); // output Display //
      }  // close bracket //
      }  // close bracket //
    }   // close bracket //
