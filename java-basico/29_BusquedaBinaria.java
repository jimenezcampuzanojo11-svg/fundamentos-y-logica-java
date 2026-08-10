//29 programa

package busquedabinaria;
import java.util.Scanner;

public class BusquedaBinaria{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    int tamaño = 0, auxiliar = 0;
    int a = 0, b = 1;
    int Valor = 0;
    int x = 0, y = 0, z = 0, w = 0;
    
    do{
    
      System.out.print("Ingresa la cantidad de datos que vas a ingresa: ");
      tamaño = Input.nextInt();
    
    }while(tamaño <= 0);
    
    System.out.println("");
    int Valores[] = new int [tamaño];
    
    for(int i = 0; i != tamaño ;i++){
    
      System.out.print("Ingresa el "+(i+1)+" valor: ");
      Valores[i] = Input.nextInt();
      
    }System.out.println("");
    
    for(int i = 0; i != tamaño ;i++){
    
      System.out.print("["+Valores[i]+"]");
      
    }System.out.println("");
    
    for(int vueltas = 1; vueltas != Valores.length ;vueltas++){
      
      a = 0;
      b = 1;
      
      for(int posiciones = 1; posiciones != Valores.length ;posiciones++){
        
        if(Valores[a] > Valores[b]){
        
        auxiliar = Valores[a];
        Valores[a] = Valores[b];
        Valores[b] = auxiliar;
        
        }a++;
         b++;
          
      }
    }System.out.println("");
    
    for(int i = 0; i != tamaño ;i++){
    
      System.out.print("["+Valores[i]+"]");
      
    }System.out.println("");
    System.out.println("");
    
    System.out.print("Ingrese el valor que esta buscando: ");
    Valor = Input.nextInt();
    System.out.println("");
    
    if(Valor >= Valores[0] && Valor <= Valores[tamaño-1]){
      
      x = 0;
      z = tamaño - 1;
      y = (x+z)/2;
      
      while(Valores[y] != Valor && w != tamaño){
        
        w++;
        
        if(Valor > Valores[y]){
        
        x = y;
        y++;
        
        }else{z = y;
               y--;}  
      }
      
      if(Valor == Valores[y]){
      
      System.out.println("Elemento ["+Valores[y]+"] encontrado en la posicion #"+y);
          
      }else{System.out.println("Elemento no encontrado.");}
      
    }else{System.out.println("Elemento no encontrado.");}
  }
}