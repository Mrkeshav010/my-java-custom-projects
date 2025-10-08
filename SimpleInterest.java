// Write a java program to find the simple Interest  //
import java.util.Scanner; // java.util package //
public class SimpleInterest // class Name //
{ // Start bracket //
    public static void main(String[] args) //Main Method//
    {  // Start bracket //
        Scanner sc =new Scanner(System.in); //Referance Variable //
        System.out.println("Enter your length of perimiter "); //Output Display //
        double Princeple = sc.nextDouble();// user input //
        double Time = sc.nextDouble();// user input //
        double Rate  = sc.nextDouble();// user input //
        double SI = (Princeple*Time*Rate)/100; // formula of Simple Interest //
        System.out.println(" Simple Interest is " + SI); //Output Display //
    } // close bracket //
}  // close bracket //
