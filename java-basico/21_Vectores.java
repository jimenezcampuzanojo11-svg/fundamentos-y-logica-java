//21 programa

package vectores;
import java.util.Scanner;

public class Vectores{
  public static void main(String args[]){
  
    Scanner Input = new Scanner(System.in);
    int a = 0, tamaño = 0, vueltas = 0, posicion;
    
    System.out.println("De que tamaño va a ser tu vector?");
    tamaño = Input.nextInt();
    Input.nextLine();
    
    System.out.println("");
    String alumno[] = new String[tamaño];
    double calificacion[] = new double[tamaño];
    
    for(;tamaño != vueltas;){
    
      a++;
    
      System.out.print("Ingresa el "+a+" alumno: ");
      alumno[vueltas] = Input.nextLine();
    
      System.out.print("Ingresa la calificacion del alumno: ");
      calificacion[vueltas] = Input.nextDouble();
      
      Input.nextLine();
      vueltas = vueltas + 1;}     
    
    System.out.println("");
    System.out.println("Que posicion deseas ver?");
    posicion = Input.nextInt();
    
    System.out.println("El alumno que se encuentra en dicha posicion es: "
    +alumno[posicion]+" y su calificacion es: "+calificacion[posicion]); 
  }
}