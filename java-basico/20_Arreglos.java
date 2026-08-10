//20 programa

package arreglos;
import java.util.Scanner;

public class Arreglos{
  public static void main (String args[]){
  
    Scanner Input = new Scanner(System.in);
    int arreglo[] = new int [5];
    int a, b = 0, c = 0;
    
    do{
    
       b = b + 1;
    
       System.out.print("Dame el "+b+"# numero de tu arreglo: ");
       a = Input.nextInt();
    
       arreglo[c] = a;
       c++;
    
    }while(c != 5);
    
    System.out.println("");
    System.out.println("Tu arreglo es: "+arreglo[0]+", "+arreglo[1]+", "+arreglo[2]+", "+arreglo[3]+", "+arreglo[4]);
  }   
}