//23 programa

package matriz;
import java.util.Scanner;

public class Matriz{
  public static void main (String args[]){
  
    Scanner Input = new Scanner(System.in);
    int Matriz[][] = new int [2][2];
    
    System.out.print("Dame el valor 1 de la primera fila: ");
    Matriz[0][0] = Input.nextInt();
    
    System.out.print("Dame el valor 2 de la primera fila: ");
    Matriz[0][1] = Input.nextInt();
    
    System.out.print("Dame el valor 1 de la segunda fila: ");
    Matriz[1][0] = Input.nextInt();
    
    System.out.print("Dame el valor 2 de la segunda fila: ");
    Matriz[1][1] = Input.nextInt();
    
    System.out.println("");
    System.out.println("["+Matriz[0][0]+"]["+Matriz[0][1]+"]");
    System.out.println("["+Matriz[1][0]+"]["+Matriz[1][1]+"]");
  }
}