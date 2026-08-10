//Practica 1

package geekipedia_1;
import java.util.Scanner;

public class GEEKIPEDIA_1{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    int v = 0, c = 0;
    double s = 0, w = 0;
    
    System.out.print("Cuantos numeros vas a querer suma: ");
    v = Input.nextInt();
    
    if(v > 0){
    
      for(;c != v;){
         
        c = c + 1; 
        System.out.println("Ingresa el "+c+" numero.");
        s = Input.nextDouble();
        w = w + s;
          
      } System.out.println("El resultado de tu suma es: "+w);    
        
    }else if(v == 0){System.out.println("El resultado de tu suma es: "+c);
    
    }else{System.out.println("Lo sentimos pero debe ingresa un numero entero positivo :(");}
  }
}