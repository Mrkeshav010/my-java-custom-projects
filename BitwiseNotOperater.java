//
import java.util.Scanner; // util java package // 
public class BitwiseNotOperater  // class name //
{ // Start Bracket //
    public static void main(String[] args) //Main Method //
    { // Start Bracket //
        Scanner sc = new Scanner(System.in);// referance variable//
        System.err.println("Enter your Number "); // output Display //                 // BITWISE "NOT" Operater //
        int num1 = sc.nextInt();  // user input //                                                  // Example : int num=5; //
        int Result = ~num1;   // Bitwise NOT operater //                                                 // ~num1=-(n+1) //(Result)
        System.err.println(Result); // output Display //
    } // close Bracket //
} // close Bracket //
