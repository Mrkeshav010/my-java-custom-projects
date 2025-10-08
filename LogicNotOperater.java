//This is NOT Operater is used to relation in between given user values //
import java .util.Scanner;
public class LogicNotOperater 
 { // start bracket //
    public static void main (String[]args) // main method //
    { // start bracket //
      Scanner sc =  new Scanner (System.in); // Refrance variable //
      System.out.println("Enter Your First Value "); // Output display //
      int num1 = sc.nextInt(); // user input //
      System.out.println("Enter Your Second Value "); // output display //     //// LOGIC "NOT" OPERATER //
      int num2 = sc.nextInt(); // user input //     
      if(!(num1>num2)) // condition (If any  "ONE"condition is TRUE then the result is TRUE)  //
      { // start barcket //
        System.out.println(" If condition is  TRUE will become FALSE and FALSE become TRUE "); //output display //
      } // close bracket //
      else //  if condition is not True then do this //
      { // start bracket //
        System.out.println("ERROR"); // output Display //
      }  // close bracket //
      }  // close bracket //
    }   // close bracket //       

