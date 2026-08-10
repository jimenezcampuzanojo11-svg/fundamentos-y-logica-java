//Practica 2

package geekipedia_2;
import java.util.Scanner;

public class GEEKIPEDIA_2{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    double a = 0, b = 0, c = 0;
    boolean O = true;
    
    do{
    
       System.out.print("Dame el primer valor: ");
       a = Input.nextDouble();
       
       System.out.print("Dame el segundo valor: ");
       b = Input.nextDouble();
       
       c = a + b;
       
       System.out.println("El resultado de suma "+a+" mas "+b+" es: "+c);
       
       System.out.println("Si deseas continua escribe true de lo contrario escribe false");
       O = Input.nextBoolean();
       System.out.println("                                                             ");
        
    }while(O == true);
  }
}