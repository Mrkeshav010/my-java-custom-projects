import java.util.Scanner; // java util package //
public class SwapNumber  // Class name //
{ // Start Bracket //
public static void main (String[]args) // Main Method //
{ // Start Bracket //
    Scanner sc =new Scanner(System.in); // Referance Variable //
    System.out.println("Enter your X value  "); // output Display //
    int X =sc.nextInt(); // user input //
    System.out.println("Enter your Y value  "); // output Display //
    int Y = sc.nextInt(); // user input //
    int Z = sc.nextInt(); // user input //
    Z=Y; // Swap the value of Z to Y //
    Y=X; // Swap the value of Y to X //
    X=Z; // Swap the value of X to Z //
    System.out.println(" Value of X ffter Swappimng "+X); // output Display //
    System.out.println(" Value of Y ffter Swappimng "+Y);  // output Display //
}    // close Bracket //
} // close Bracket //

