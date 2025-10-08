// This  is Bitwise "AND" Operater is used to perform operation over binary bits of a Given Number //
import java.util.Scanner; // java util package //
public class BitwiseAndOperater // main class //
{ // Start bracket //
    public static void main(String[] args) // main method //
    { // Start bracket //
       Scanner sc = new Scanner(System.in); //Refarance Variable //
       System.out.println("Enter your first value "); // output Display //       // BITWISE "AND" Operater//        2+1= 3 (RESULT)
       int num1 = sc.nextInt();// user input //                                              // EXAMPLE :32  16  8  4  "2"  "1"  //
       System.err.println("Enter your Second value ");// output Display //               //        27 :     1  1  0   1    1
       int num2 = sc.nextInt();// user input //                                           //         39 : 1   0  0  1   1    1  //
       int Result = num1&num2;// Bitwise AND operater //                                               
       System.err.println(Result);// output Display//                                                  //  0  0  0   0  1    1  //
    } // close bracket //
} // close bracket //
