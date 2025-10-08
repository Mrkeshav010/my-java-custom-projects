import java.util.Scanner; // java util package //
public class ForLoop
{
   public static void main(String[]args)
   {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your First point ");
      int x = sc.nextInt();
      System.out.println("Enter your End point ");
      int y = sc.nextInt();
      for( int i=x;i<=y;i++)
      {
        System.out.println(i);
      }
      

   }
}