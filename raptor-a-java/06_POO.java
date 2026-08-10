/*6 programa de rap
POO*/

package poo;
import java.util.Scanner;

public class POO{
 public static void main (String args[]){

    Scanner base = new Scanner (System.in);
    Scanner altura = new Scanner (System.in);
    
    int b = 0;
    int h = 0;
    int m2 = 2500;
    int Area = 0;
    int Costo = 0;
    
    System.out.println("Introduce la base");
    b = base.nextInt();
    
    System.out.println("Introduce la altura");
    h = altura.nextInt();
    
    Area = b*h;
    Costo = Area*m2;
    
    System.out.println("El precio es "+Costo+"$");
 }
}