//26 programa

package burbuja;
import java.util.Scanner;

public class Burbuja{
  public static void main(String args[]){
  
    Scanner Input = new Scanner (System.in);
    int vueltas = 1, posiciones = 1, auxiliar = 0, tamaño = 0;
    int a = 0, b = 1;
    
    do{
    
      System.out.print("Ingresa el numero de datos que vas a ordenar: ");
      tamaño = Input.nextInt();
    
    }while(tamaño <= 0);
    int Datos[] = new int[tamaño];
    
    for(int i = 0; i < Datos.length ;i++){
    
      System.out.print("Ingresa el "+(i+1)+" numero: ");
      Datos[i] = Input.nextInt();
    
    }System.out.println("");
    
    for(int i = 0; i < Datos.length ;i++){
    
      System.out.print("["+Datos[i]+"]");
    
    }System.out.println("");
    
    while(vueltas < Datos.length){
      
      a = 0;
      b = 1;
      posiciones = 1;
      vueltas++;
      
      while(posiciones < Datos.length){
      
        posiciones++; 
          
        if(Datos[a] > Datos[b]){
      
        auxiliar = Datos[a];
        Datos[a] = Datos[b];
        Datos[b] = auxiliar;
        
        a++;
        b++;
        
        }else{a++;
              b++;}
      }
       
    }System.out.println("");
    
    for(int i = 0; i < Datos.length ;i++){
    
      System.out.print("["+Datos[i]+"]");
    
    }System.out.println("");
  }
}