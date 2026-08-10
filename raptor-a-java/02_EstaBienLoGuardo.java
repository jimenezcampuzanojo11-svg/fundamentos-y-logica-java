/*Segundo programa de raptor*/

package estabienloguardo;
import java.util.Scanner;

public class EstaBienLoGuardo{
   public static void main(String args[]){
   
   Scanner num1 = new Scanner (System.in);
   Scanner num2 = new Scanner (System.in);
   int a = 0;
   int b = 0;
   
   System.out.println("Escribe el valor de num1 ");
   a = num1.nextInt();
   System.out.println("Escribe el valor de num2 ");
   b = num2.nextInt();
   
   System.out.println("El resultado es "+a*b);
   
 }
}