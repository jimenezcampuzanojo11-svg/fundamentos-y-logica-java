//17 programa

package comparacion;
import java.util.Scanner;

public class Comparacion{
  public static void main(String args[]){
    
    Scanner Input = new Scanner (System.in);
    String nombre1 = "", nombre2 = "";
    
    System.out.println("Cual es el primer nombre?");
    nombre1 = Input.nextLine();
    
    System.out.println("Cual es el segundo nombre?");
    nombre2 = Input.nextLine();
    
    if(nombre1.equals(nombre2)){
      System.out.println("Los nombres son iguales.");
      
    }else{
      System.out.println("Los nombres son diferentes.");
    }
  }
}