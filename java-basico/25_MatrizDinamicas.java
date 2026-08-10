//25 programa

package matrizdinamicas;
import java.util.Scanner;

public class MatrizDinamicas{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    int f = 0, c = 0, i = 1;
    int filas = 0, columnas = 0;
    
    do{
    
      System.out.print("Ingresa la cantida de filas: ");
      filas = Input.nextInt();
    
      System.out.print("Ingresa la cantida de columnas: ");
      columnas = Input.nextInt();
        
    }while(filas <= 0 || columnas <= 0);
    
    System.out.println("");
    int Matriz[][] = new int [filas][columnas];
    
    while(f < filas){
    
      while(c < columnas){
      
        Matriz[f][c] = i; 
        System.out.print("["+Matriz[f][c]+"]");
        i++;
        c++;
        
      }System.out.println(); 
       c = 0;
       f++;
    }
  }
}