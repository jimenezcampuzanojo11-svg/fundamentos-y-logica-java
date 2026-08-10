//Sextor programa 

package input;
import java.util.Scanner;

public class Input{
public static void main(String args[]){

Scanner a = new Scanner(System.in);
String nombre = "";

System.out.println("¿Cual es tu nombre?");
nombre = a.nextLine();

System.out.println("Hola "+nombre);

 }   
}