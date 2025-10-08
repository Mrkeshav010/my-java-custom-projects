// This Program is BITWISE LEFTSHIFT Operater //
import java.util.Scanner; // util java package //                             // Fast of all will convert the given number/value into binary bits 
public class BitwiseLeftShiftOperater // class name //                         then we will go to the right hand side of binary bits and we will  
{ // start Bracket //                                                         add that many number of Zeros how many number of Shift we have Perform // 
 public static void main(String[] args) // main method //                   
 { // start Bracket //
  Scanner sc = new Scanner(System.in);// Referasnce variable //                          // BITWISE LEFTSHIFT Operater //
  System.err.println("Enter your Number"); // Start Bracket //                          // Example : num = 47; //
  int num1 =sc.nextInt(); //user input //                                                            // 32  16  8  4  2  1  //
  System.err.println("enter your how many times performs "); // output dispaly // // num1 =47;        1    0  1  1  1  1  // (Binary) //
  int num2 = sc.nextInt(); // user input //                                                    //  256 128 64 32 16 8 4 2 1 //             
  int Result = num1<<num2; // BITWISE LEFTSHIFT Operater //                  //num2 = 3;             1 0   1   1  1 1 0 0 0 //
  System.err.println(Result); //output display //                                           // Result = 256+128+64+32+16+8 = 376(Ans) //
 }  // close bracket //
} // close bracket //
