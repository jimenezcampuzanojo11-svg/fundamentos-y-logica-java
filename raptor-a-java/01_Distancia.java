/*Primer programa de rap
SQRT(((X2-X1))^2+((Y2-Y1)^2))*/

package distancia;
import java.util.Scanner;
public class Distancia{
public static void main (String args[]){

   Scanner X1 = new Scanner (System.in);
   Scanner X2 = new Scanner (System.in);
   Scanner Y1 = new Scanner (System.in);
   Scanner Y2 = new Scanner (System.in);
   int a = 0;
   int b = 0;
   int c = 0;
   int d = 0;
   int r = 0;
   
   System.out.println("Dame el valor de X1");
   a = X1.nextInt(); 
   System.out.println("Dame el valor de X2");
   b = X2.nextInt();
   System.out.println("Dame el valor de Y1");
   c = Y1.nextInt();
   System.out.println("Dame el valor de Y2");
   d = Y2.nextInt();
   
   r = ((b-a)*(b-a)) + ((d-c)*(d-c));
   
   System.out.println("El resultado es:");
   System.out.println(Math.sqrt(r));
   
 }
}
