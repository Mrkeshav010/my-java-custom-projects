// Write a java program to find Perimiter of Rectangle //
import java.util.Scanner; // java.util package //
public class PerimiterofRectangle // class Name //
{ // Start bracket //
    public static void main(String[] args) //Main Method//
    {  // Start bracket //
        Scanner sc =new Scanner(System.in); //Referance Variable //
        System.out.println("Enter your length of perimiter "); //Output Display //
        int Length = sc.nextInt(); // User Input //
        System.out.println("Enter your Width of perimiter "); //Output Display //
        int Width = sc.nextInt(); // User Input //
        int Result = 2*(Length + Width); // Formula of //
        System.err.println("The Area of Circle "+Result); //Output Display //
    } // close bracket //
}  // close bracket //
