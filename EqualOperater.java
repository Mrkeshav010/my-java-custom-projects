// This Equal Operater is used to relation in between given user values //
import java .util.Scanner;//java util Package //
public class EqualOperater // Class Name //
{ // Start bracket //
 public static void main(String[] args) // main Method //
     { // Start Bracket //
       Scanner sc = new Scanner(System.in);// Referance Variable //               //**RELATIONAL OPERATOR *//
       System.err.println("Enter your First Number");// Output display //              // EQUAL OPERATER //
       int num1 = sc. nextInt(); // user Input //
       System.err.println("Enter your second Number");// Output Display //
       int num2 = sc.nextInt();// user input //
       boolean Result = (num1==num2);// Output of Relation Operater is allways BOLLEAN in a nature //
       System.err.println(Result); // output Display //
     } // close Bracket //
} // close bracket //
