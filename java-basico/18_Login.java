//18 programa

package login;
import java.util.Scanner;

public class Login{
  public static void main(String args[]){
  
    Scanner Input = new Scanner (System.in);
    String nombre = "", contraseña = "";
    String nombre2 = "", contraseña2 = "";
    
    System.out.print("Ingrese su nombre: ");
    nombre = Input.nextLine();
    
    System.out.print("Ingrese la contraseña: ");
    contraseña = Input.nextLine();
    
    while(!nombre.equalsIgnoreCase(nombre2) || !contraseña.equals(contraseña2)){
      
      System.out.print("Ingrese su nombre nuevamente: ");
      nombre2 = Input.nextLine();
    
      System.out.print("Ingrese la contraseña nuevamente: ");
      contraseña2 = Input.nextLine();  
      
      if(nombre.equalsIgnoreCase(nombre2) && contraseña.equals(contraseña2)){
      
      System.out.println("Inicio de secion correcto "+nombre+".");
      
      }else{System.out.println("Nombre de usuario o password incorrectos.");
      System.out.println("");}     
    }
  }
}