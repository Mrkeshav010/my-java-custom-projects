// write a program to convert the Decimal to Octal//
import java.util.Scanner; // java.util package///
public class DecimaltoOctal  // class name //
 {  // start barcket//
 public static void main(String[]args) // main class //
 {   // start  barcket//
    Scanner sc=new Scanner(System.in);// referance variable//
    System.out.println("enter your decimal number"); //output display//
    int num =sc.nextInt(); // datatype (int)variable name (num )= value(user provied)//
    String RES= Integer.toOctalString(num);//datatype (String)variable name (RES )= value(user provied convert value)//
    System.out.println("convert value is "+RES);// output display//
    }   //close barcket//
}// close barcket//
