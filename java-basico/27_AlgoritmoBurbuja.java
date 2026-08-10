//27 programa

package algoritmoburbuja;
import java.util.Scanner;

public class AlgoritmoBurbuja{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    String nombre = "";
    int posiciones = 1, vueltas = 1, tamaño = 0;
    int a = 0, b = 1;
    double auxiliar = 0;
    
    do{
    
      System.out.print("Ingresa el numero de alumnos que vas a ingresa: ");
      tamaño = Input.nextInt();
      Input.nextLine();
        
    }while(tamaño <= 0);
    
    String alumno[] = new String[tamaño];
    Double promedio[] = new Double[tamaño];
    
    for(int i = 0; i != tamaño; i++){
    
      System.out.print("Ingresa el nombre del "+(i+1)+" alumno: ");
      alumno[i] = Input.nextLine();
      
      System.out.print("Ingresa el promedio del "+(i+1)+" alumno: ");
      promedio[i] = Input.nextDouble();
      Input.nextLine();
    }System.out.println("");
    
    for(int i = 0; i != tamaño; i++){
    
      System.out.println("Nombre: "+alumno[i]+" Promedio: ["+promedio[i]+"]");
    }System.out.println("");
    
    while(vueltas != tamaño){
      
      vueltas++;
      posiciones = 1;
      
      a = 0;
      b = 1;
      
      while(posiciones != tamaño){
      
        if(promedio[b] > promedio[a]){
        
        auxiliar = promedio[a];
        nombre = alumno[a];
        
        promedio[a] = promedio[b];
        alumno[a] = alumno[b];
        
        promedio[b] = auxiliar;
        alumno[b] = nombre;}
        
        posiciones++;
        a++;
        b++;
          
      }
    }
    
    for(int i = 0; i != tamaño; i++){
    
      if(promedio[i] >= 8){
      
      System.out.println("Nombre: "+alumno[i]+" Promedio: ["+promedio[i]+"]. Con derecho a beca.");
      
      }else{
      
      System.out.println("Nombre: "+alumno[i]+" Promedio: ["+promedio[i]+"]. Sin derecho a beca.");}  
      
    }System.out.println();
  }
}