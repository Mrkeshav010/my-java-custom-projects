// Write a java program to find the area of circle //
import java.util.Scanner; // java.util package //
public class AreaofCircle // class Name //
{ // Start bracket //
    public static void main(String[] args) //Main Method//
    {  // Start bracket //
        Scanner sc =new Scanner(System.in); //Referance Variable //
        System.out.println("Enter your Redius "); //Output Display //
        double r = sc.nextDouble(); // User Input //
        double Result = 3.14*r*r; // Formula of aera of circle //
        System.err.println("The Area of Circle"+Result); //Output Display //
    } // close bracket //
}  // close bracket //
