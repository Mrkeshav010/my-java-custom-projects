// This is a  Bitwise XOR Operater 
import java.util.Scanner; // java util package //
public class BitwiseXorOperater // class name //
{ // start Bracket //
 public static void main(String[] args)// main Methoad //
  { // Start bracket //
    Scanner sc = new Scanner(System.in); //Referance Variable //                                  //  EXAMPLE  OF BITWISE "XOR" OPERATER  //
    System.out.println("Enter Your First Number");// output display //                //   32  16  8  4  2  1    //
    int num1 = sc.nextInt();// user input //                                           // 15:        1  1  1  1    //
    System.out.println("Enter Your Second Number "); //.output display //           //  25:    1   1  0  0  1    //
    int num2 = sc.nextInt();//user input //                           
    int Result =num1^num2; // Bitwise XOR Operater //                                        //  1   0  1  1  0    //
    System.out.println(Result); //output display //                               //  RESULT : 16+4+2 = 22  //
  } // close bracket //
    
} // close bracket //
