// write a program to convert the decimal to Hexadecimal //
import java.util.Scanner; // java.util package///
public class  Decimaltohexadecimal //class name //
 {  // start barcket//
 public static void main(String[]args) // main class //
 {   // start  barcket//
    Scanner sc=new Scanner(System.in);// referance variable//
    System.out.println("enter your decimal number"); //output display//
    int N1=sc.nextInt(); // data type (int) variable name (N1) = value(user provaid)//
    String RES = Integer.toHexString(N1);// datatype (String) variable name (RES) = value(user provaid)//
    System.out.println("The Result is "+RES);//output display//
 }   //close barcket//
}// close barcket//
