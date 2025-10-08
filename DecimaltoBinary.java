// write a program to convert the decimal to bainary//
import java.util.Scanner; // java.util package///
public class  DecimaltoBinary //class name //
 {  // start barcket//
 public static void main(String[]args) // main Method //
 {   // start  barcket//
    Scanner sc=new Scanner(System.in);// referance variable//
    System.out.println("enter your decimal number"); //output display//
    int N1=sc.nextInt(); // data type (int) variable name (N1) = value(user provaid)//
    String RES = Integer.toBinaryString(N1);// datatype (String) variable name (RES) = value(user provaid)//
    System.out.println("The Result is "+RES);//output display//
 }   //close barcket//
}// close barcket//
