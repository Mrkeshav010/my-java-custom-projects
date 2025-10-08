//  This Program is RIGHTSHIFT Oprater //
import java.util.Scanner;// java util package //                               // Fast of all we will convert the given value into Binary Bits 
public class BitwiseRightShiftOperater //Class Name //                           then perform the right hand side of the binary bit we will destory 
{  // close Bracket //                                                           that many number of bits  how many number of Shift we have to use //    
public static void main(String[] args) // main method //
 { // start Bracket //
  Scanner sc = new Scanner(System.in);// Referasnce variable //                          // BITWISE RIGHTSHIFT Operater //
  System.err.println("Enter your Number"); // Start Bracket //                          // Example : num = 47; //
  int num1 =sc.nextInt(); //user input //                                                            // 32  16  8  4  2  1  //
  System.err.println("enter your how many times performs "); // output dispaly // // num1 =57;        1    1  1  0  0  1  // (Binary) //
  int num2 = sc.nextInt(); // user input //                                                    //  256 128 64 32 16 8 4 2 1 //             
  int Result = num1>>num2; // BITWISE RIGHTSHIFT Operater //                  //num2 = 4;             1  1  (1  0  0  1) //
  System.err.println(Result); //output display //                                                           (Delete:num2:4(how many times))
 }  // close bracket //                                                                               2+1=3(Answer)
} // close Bracket//

                            