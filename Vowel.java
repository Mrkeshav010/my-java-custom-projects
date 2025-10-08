// Write a java program to find the VOWEL number in user given character //
import java.util.Scanner; // java util package //
public class Vowel // class name //
{ // start Bracket //
 public static void main(String[] args) // main method //
 { //Start Bracket //
 Scanner sc = new Scanner(System.in); // Referance Variable //
 System.err.println("Enter your Charater"); // output display //
 char ch = sc.next().charAt(0); // user input //
 if(ch=='a'|| ch=='e'||ch=='i'|| ch=='o'||ch=='u'||ch=='A'|| ch=='E'||ch=='I'|| ch=='O'||ch=='U') // vowel alphabet //
 { //Start Bracket //
    System.err.println("This Charater is Vowel Alphabet"); // user input //
 } // close Bracket //
else  //  if condition is not True then do this //
{ // start Bracket //
    System.err.println("This Charater is not a Vowel Alphabet"); //output display //
} // close Bracket //
 }    // close Bracket //
} // close Bracket //
