 // NESTEDIFSTATEMENT // 
import java.util.Scanner; // java util package //
public class NestedIfStatement // class name //
{ // Start Bracket //
    public static void main(String[] args) // Main Method //
    { // Start Bracket //
        Scanner sc = new Scanner(System.in);  // Referance Variable //               // NestedIfstatement //
        System.out.println("Enter your Age: ");// output Display //                         // It is used When you need to check more than one condition 
        int age = sc.nextInt();// user input //                                     // But the Second condition should only be checked if the fir
        System.out.println("Enter your Weight: ");// Output Display //
        int weight = sc.nextInt(); //user input //
        if (age >= 18) // condition 1//
        { // Start Bracket //
         if(weight>= 55) // First condition passed, now check weight //
         {  // Start Bracket //
          System.out.println("This person is eligible for blood donation");
          } // close Bracket //
          else 
          {  // Start Bracket //
                System.out.println("This person is not eligible to donate due to low weight.");
            } // close Bracket //
        }  // close Bracket //
        else
        {  // Start Bracket //
            System.out.println("This person is not eligible to donate due to age.");
        } // close Bracket //
    } // close Bracket //
} // close Bracket //