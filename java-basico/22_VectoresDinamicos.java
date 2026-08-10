//22 programa

package vectoresdinamicos;
import java.util.Scanner;

public class VectoresDinamicos{
  public static void main (String args[]){
  
    Scanner Input = new Scanner(System.in);
    int longitud = 0, a = 0;
    
    System.out.print("Ingresa el tamaño de tu arreglo: ");
    longitud = Input.nextInt();
    int Vector[] = new int[longitud];
    
    for(int i = 0; i<Vector.length ;i++){
       
       a++;
       System.out.print("Ingresa el "+a+" numero de tu arreglo: ");
       Vector[i] = Input.nextInt();
    }
    
    System.out.println("");
    System.out.println("Tu arreglo es este:");
    
    for(int n = 0; n<Vector.length ;n++){
    
       System.out.print("["+Vector[n]+"]");  
        
    }System.out.println("");
  }
}