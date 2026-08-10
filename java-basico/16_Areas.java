//16 programa

package areas;
import java.util.Scanner;

public class Areas{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in), Entrada = new Scanner(System.in);
    String a = "", u = "";
    double b = 0, h = 0, R = 0;
    int opcion = 0;
    
    for(;!a.equalsIgnoreCase("si");){
      
      System.out.println("Que opcion deseas selecciona:");
      System.out.println("1 para calcula el area de un rectangulo o 2 para el area de un triangulo.");
      opcion = Input.nextInt();
      
      System.out.println("Vas a querer salir luego de que termine la opcion que elegiste?");
      a = Entrada.nextLine();
      
      switch(opcion){
        
          case 1: System.out.println("Cual es la base?");
                  b = Input.nextDouble();
                  
                  System.out.println("Cual es la altura?");
                  h = Input.nextDouble();
                  
                  System.out.println("Cual es la unidad de medida que vas a usar?");
                  u = Entrada.nextLine();
                  
                  R = b*h;
                  System.out.println("El area de tu rectangulo es: "+R+" "+u+"^2");
                  
                  System.out.println("                                          ");
                  break;
                  
          case 2: System.out.println("Cual es la base?");
                  b = Input.nextDouble();
                  
                  System.out.println("Cual es la altura?");
                  h = Input.nextDouble();
                  
                  System.out.println("Cual es la unidad de medida que vas a usar?");
                  u = Entrada.nextLine();
                  
                  R = (b*h)/2;
                  System.out.println("El area de tu triangulo es: "+R+" "+u+"^2");
                  
                  System.out.println("                                         ");
                  break;
                  
          default: System.out.println("opcion no disponible actualmente unu.");
                   System.out.println("                                     ");
                   break;
      }
    }
  }
}