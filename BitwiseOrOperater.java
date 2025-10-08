//
import java.util.Scanner;
public class BitwiseOrOperater 
{ 
    public static void main(String[] args) // main method //
    { // Start bracket //
       Scanner sc = new Scanner(System.in); //Refarance Variable //
       System.out.println("Enter your first value "); // output Display //       // BITWISE "OR" Operater//          16+8+4+2+1 = 31 (RESULT)
       int num1 = sc.nextInt();// user input //                                              // EXAMPLE :32  16  8  4  "2"  "1"  //
       System.err.println("Enter your Second value ");// output Display //               //        19 :     1  0  0   1    1   //
       int num2 = sc.nextInt();// user input //                                           //         29 :     1  1  1   0    1   //
       int Result = num1|num2;// Bitwise AND operater //                                               
       System.err.println(Result);// output Display//                                                   //    1  1  1    1     1   //
    } // close bracket //
} // close bracket //

