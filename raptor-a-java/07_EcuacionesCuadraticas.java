/*7 programa rap
Programa que resuelva ecuaciones cuadraticas*/

package ecuacionescuadraticas;
import java.util.Scanner;

public class EcuacionesCuadraticas{
  public static void main (String args[]){
  
      Scanner entrada = new Scanner (System.in);
      double a = 0, b = 0, c = 0;
      double d = 0, f = 0;
      double X1 = 0, X2 = 0;
      
      System.out.println("Ingresa el valor de a");
      a = entrada.nextDouble();
      
      System.out.println("Ingresa el valor de b");
      b = entrada.nextDouble();
      
      System.out.println("Ingresa el valor de c");
      c = entrada.nextDouble();
      
      d = (Math.pow(b, 2))+(-4*a*c);
      
      if (d>0 || d==0){
          
         f = Math.pow(d, 1.0/2.0);
         X1 = (-b+f)/(2*a);
         X2 = (-b-f)/(2*a);
         
         System.out.println("La primera solucion de tu ecuacion es  "+X1+" y la segunda solucion es "+X2);
         
      } else {
        System.out.println("Tu ecuacion no tiene solucion en numeros reales");
      } 
  }
}