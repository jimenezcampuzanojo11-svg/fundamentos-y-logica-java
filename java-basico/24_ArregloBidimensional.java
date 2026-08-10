//24 programa

package arreglobidimensional;
import java.util.Scanner;

public class ArregloBidimensional{
  public static void main (String args[]){
  
    Scanner Input = new Scanner(System.in);
    String nombre;
    int c = 0, v = 0;
    int filas, columnas;
    
    System.out.print("Ingresa la cantidad de filas: ");
    filas = Input.nextInt();
    
    System.out.print("Ingresa la cantidad de columnas: ");
    columnas = Input.nextInt();
    Input.nextLine();
    
    String Arreglo[][] = new String [filas][columnas];
    
    for(c = 0 ;c < filas; c++){
      
      for(v = 0 ;v < columnas; v++){
          
        System.out.println("Ingresa el nombre de la fila "+(c+1)+" y columna "+(v+1));    
        Arreglo[c][v] = Input.nextLine();
        
      }
    }
    
    System.out.println("");
    
    for(c = 0 ;c < filas; c++){
      
      for(v = 0 ;v < columnas; v++){
          
        System.out.print("["+Arreglo[c][v]+"]");    
        
      }System.out.println();
    }
  }
}