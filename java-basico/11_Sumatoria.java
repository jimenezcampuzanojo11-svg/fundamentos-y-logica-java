//11 programa 

package sumatoria;
import java.util.Scanner;

public class Sumatoria{
  public static void main(String args[]){
  
      Scanner Input = new Scanner(System.in);
      int vueltas = 0, ciclos = 0;
      double numero = 0, resultado = 0;
      
      System.out.println("Cuantas vueltas vas a querer hacer?");
      vueltas = Input.nextInt();
      
      if(vueltas > 0){
      
        do{
          ciclos = ciclos + 1;
          resultado =  numero;
          
          System.out.println("Ingresa el "+ciclos+" numero.");
          numero = Input.nextDouble();
          
          numero = numero+resultado;
          
        }while(vueltas != ciclos);
      
      System.out.print("El resultado de tu sumatoria es: "+numero);
          
      }else{System.out.println("El numero de las vueltas debe ser un numero entero positivo.");}
  }
}