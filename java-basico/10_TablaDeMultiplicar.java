//10 programa :)

package tablademultiplicar;
import java.util.Scanner;

public class TablaDeMultiplicar{
 public static void main (String args[]){
  
    Scanner Input = new Scanner (System.in);
    double Num1 = 0, Multiplicacion = 0;
    
    System.out.print("Ingresa el numero uno: ");
    Num1 = Input.nextDouble();
    System.out.println("                     ");
    
    System.out.print("¿Hasta que numero vas a querer que se multiplique?: ");
    Multiplicacion = Input.nextDouble();
    System.out.println("                                                  ");
    
    System.out.println("LA TABLA DEL "+Num1);
    System.out.println("                  ");
    
    if (Math.floor(Multiplicacion) == Multiplicacion){
        
        if(Multiplicacion >= 0){
        
         int contador = -1;
         double Resultado = 0;
         
         for (;contador!=Multiplicacion;){
        
           contador = contador + 1;
           Resultado = Num1*contador;
           System.out.println(Num1+" x "+contador+" = "+Resultado);
           
         }
        }else{
         
         int contador = 1;
         double Resultado = 0;
         
         while(contador != Multiplicacion){
           
           contador = contador - 1;
           Resultado = Num1*contador;
           System.out.println(Num1+" x "+contador+" = "+Resultado);
           
         }
        }
    
    }else{System.out.println("El numero de la multiplicacion debe ser entero.");}
    
 }
}