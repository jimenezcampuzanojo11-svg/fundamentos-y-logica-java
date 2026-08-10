//19 programa

package caracteres;
import java.util.Scanner;

public class Caracteres{
  public static void main (String args[]){
  
    Scanner Input = new Scanner(System.in);
    String cadena, texto;
    int a, b, c;
    
    System.out.print("Ingresa tu cadena de caracteres: ");
    cadena = Input.nextLine();
    
    a = cadena.length();
    
    System.out.println("La cadena de caracteres poseer "+a+" caracteres.");
    System.out.println("");
    
    System.out.println("Que parte de la cadena desea obtener?");
    System.out.print("Ingrese el inicio: ");
    b = Input.nextInt();
    
    System.out.print("Ingrese el final: ");
    c = Input.nextInt();
    System.out.println("");
    
    texto = cadena.substring(b, c);
    System.out.println("Esta es la parte de la cadena que solicito: "+texto);
  }
}