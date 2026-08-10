//9 Programa

package loop;
import java.util.Scanner;

public class Loop{
  public static void main (String args[]){
  
      Scanner input = new Scanner(System.in);
      int a = 0;
      
      System.out.println("Ingrese el valor de a");
      a = input.nextInt();
      
      for (; a<100; a+=5 ){}
      
      System.out.println("Felicidades a ya es mayor a 100");
  
  }
}